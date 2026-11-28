# TeleClean

TeleClean is an unofficial native Android client based on [Telegram for Android](https://github.com/TelegramMessenger/Telegram-Android). It connects to Telegram using the [Telegram API](https://core.telegram.org/api).

The chat list uses full-width bottom navigation and hides folder tabs by default. Open **Settings > Chat Settings > Chat list display** to show folders or choose unread indicators for private chats, groups, and channels. These settings control only the appearance of unread badges and folder tabs.

## Build

The Android workflow uses JDK 17, Android SDK 36, NDK 27.2.12479018, CMake 3.22.1, and the Gradle wrapper. Pushes and pull requests build an installable debug APK with the package ID `com.poseidon761.teleclean.debug`. Telegram sign-in and Firebase notifications require application credentials.

For a signed APK, add the following Actions secrets and run the Android workflow with the signed build option enabled. The APK is available as a workflow artifact.

| Secret | Value |
| --- | --- |
| `TELECLEAN_API_ID`, `TELECLEAN_API_HASH` | Credentials for TeleClean from [Telegram](https://my.telegram.org) |
| `TELECLEAN_FIREBASE_JSON` | Firebase Android configuration for `com.poseidon761.teleclean` |
| `TELECLEAN_KEYSTORE_BASE64` | Base64-encoded release keystore |
| `TELECLEAN_STORE_PASSWORD`, `TELECLEAN_KEY_ALIAS`, `TELECLEAN_KEY_PASSWORD` | Release signing credentials |
| `TELECLEAN_MAPS_API_KEY` | Optional, restricted Maps SDK key for the release package and certificate |

Keep a backup of the release key and use it for every update. Increment the standalone Gradle version code for each release. Use the package ID `com.poseidon761.teleclean` for each release.

## License

TeleClean is distributed under [GPL-2.0](LICENSE). Telegram for Android source code and upstream contributions retain their original copyright and attribution.
