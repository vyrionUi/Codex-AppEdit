// Puente JNI mínimo hacia el Discord Social SDK (API C++ "discordpp").
// AVISO: escrito contra la documentación oficial; NO se ha compilado con el AAR real
// (la licencia del SDK impide redistribuirlo y se descarga desde el Developer Portal).
// Sin Client Secret ni tokens: solo Application ID + Rich Presence vía RPC (Android, SDK 1.10+).
#include <jni.h>

#include <atomic>
#include <chrono>
#include <memory>
#include <mutex>
#include <string>
#include <thread>
#include <cstdint>

// Discord Social SDK's C++ wrapper implementation must be defined in exactly one TU.
#define DISCORDPP_IMPLEMENTATION
#include "discordpp.h"

namespace {
constexpr int kOk = 0;
constexpr int kFailed = 1;
constexpr int kTimeout = 2;
constexpr int kNotInitialized = 3;
constexpr auto kCallTimeout = std::chrono::seconds(8);

std::mutex g_mutex;
std::shared_ptr<discordpp::Client> g_client;

std::string ToString(JNIEnv* env, jstring s) {
  if (s == nullptr) return {};
  const char* chars = env->GetStringUTFChars(s, nullptr);
  if (chars == nullptr) return {};
  std::string out(chars);
  env->ReleaseStringUTFChars(s, chars);
  return out;
}

// Bombea callbacks del SDK hasta que `done` cambie o venza el tiempo.
int Pump(const std::shared_ptr<std::atomic<int>>& done) {
  const auto deadline = std::chrono::steady_clock::now() + kCallTimeout;
  while (done->load() < 0) {
    if (std::chrono::steady_clock::now() > deadline) return kTimeout;
    discordpp::RunCallbacks();
    std::this_thread::sleep_for(std::chrono::milliseconds(20));
  }
  return done->load();
}
}  // namespace

extern "C" JNIEXPORT jboolean JNICALL
Java_com_example_presence_NativeDiscordBridge_nativeInit(JNIEnv*, jclass, jlong applicationId) {
  std::lock_guard<std::mutex> lock(g_mutex);
  if (g_client) return JNI_TRUE;
  g_client = std::make_shared<discordpp::Client>();
  g_client->SetApplicationId(static_cast<uint64_t>(applicationId));
  return JNI_TRUE;
}

extern "C" JNIEXPORT jint JNICALL
Java_com_example_presence_NativeDiscordBridge_nativeUpdate(JNIEnv* env, jclass, jstring details,
                                                           jstring state, jlong startEpochSeconds) {
  std::lock_guard<std::mutex> lock(g_mutex);
  if (!g_client) return kNotInitialized;

  discordpp::Activity activity;
  activity.SetType(discordpp::ActivityTypes::Playing);
  activity.SetDetails(ToString(env, details));
  const std::string stateStr = ToString(env, state);
  if (!stateStr.empty()) activity.SetState(stateStr);
  discordpp::ActivityTimestamps timestamps;
  timestamps.SetStart(static_cast<uint64_t>(startEpochSeconds));
  activity.SetTimestamps(timestamps);

  auto done = std::make_shared<std::atomic<int>>(-1);
  g_client->UpdateRichPresence(activity, [done](discordpp::ClientResult result) {
    done->store(result.Successful() ? kOk : kFailed);
  });
  return Pump(done);
}

extern "C" JNIEXPORT jint JNICALL
Java_com_example_presence_NativeDiscordBridge_nativeClear(JNIEnv*, jclass) {
  std::lock_guard<std::mutex> lock(g_mutex);
  if (!g_client) return kNotInitialized;
  g_client->ClearRichPresence();
  for (int i = 0; i < 5; ++i) {  // ClearRichPresence no tiene confirmación: se bombea brevemente
    discordpp::RunCallbacks();
    std::this_thread::sleep_for(std::chrono::milliseconds(20));
  }
  return kOk;
}

extern "C" JNIEXPORT void JNICALL
Java_com_example_presence_NativeDiscordBridge_nativeShutdown(JNIEnv*, jclass) {
  std::lock_guard<std::mutex> lock(g_mutex);
  g_client.reset();
}
