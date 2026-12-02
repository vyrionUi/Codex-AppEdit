cmake_minimum_required(VERSION 3.22.1)
project(codex_discord_bridge LANGUAGES CXX)

set(CMAKE_CXX_STANDARD 20)
set(CMAKE_CXX_STANDARD_REQUIRED ON)
set(CMAKE_CXX_EXTENSIONS OFF)

# discord_partner_sdk.aar exports headers and native libraries through Prefab.
# Gradle enables android.buildFeatures.prefab when -PdiscordSdk=true is supplied.
find_package(discord_partner_sdk REQUIRED CONFIG)

add_library(codex_discord_bridge SHARED discord_bridge.cpp)
target_link_libraries(
    codex_discord_bridge
    PRIVATE
    discord_partner_sdk::discord_partner_sdk
    log
)
