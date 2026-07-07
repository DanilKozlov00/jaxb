# CarConfig Reader

Minimal read-only Android APK for Geely/LGE factory diagnostics.

The app only sends the existing safe read command:

```text
AT+CAR_CONFIG_READ_REQ:191
```

via `FACTORY_COMMAND_REQUEST` (`561011200`) and polls `FACTORY_COMMAND_RESULT` (`561011201`). It does not send MP-mode commands, MICOM write frames, HIDL `set()` calls, or reset/factory-default requests.

## Signing / install notes

The manifest requests:

- `geely.car.permission.FACTORY`
- `android.car.permission.CAR_VENDOR_EXTENSION`
- shared library `lge.car` via `<uses-library android:name="lge.car" android:required="true" />`

On the vehicle, sign the APK with the platform/test key. If a normal install is still denied, install it as a system or priv-app. Only add `android:sharedUserId="android.uid.system"` if the platform build requires it and the APK is installed as a system app.

## Expected behavior

1. Tap **Read telematics region (CarConfig 191)**.
2. The app binds to `com.lge.car/.LgeCarService`.
3. It obtains the `property` binder via `ILgeCar.getLgeCarService("property")`.
4. It writes `AT+CAR_CONFIG_READ_REQ:191` to `FACTORY_COMMAND_REQUEST`.
5. It polls `FACTORY_COMMAND_RESULT` and prints the raw response on screen and in logcat.

Useful logcat filter:

```bash
adb logcat -s CarConfigReader MPAT.GeelyFactoryAtCmdService MPAT.GeelyAtCmdServer MPAT.CarConfig MPAT.Micom
```
