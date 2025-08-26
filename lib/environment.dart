import 'package:package_info_plus/package_info_plus.dart';

const apiBaseUrlProd = "https://productionUrls.com";
const apiBaseUrlDev = 'https://devurls.com';
const apiBaseUrlStaging = 'https://stagingurls.com';

enum EnvironmentType {
  dev(apiBaseUrlDev),
  prod(apiBaseUrlProd),
  staging(apiBaseUrlStaging);

  const EnvironmentType(this.apiBaseUrl);
  final String apiBaseUrl;
}

class Environment {
  static EnvironmentType? _current;

  static Future<EnvironmentType> current() async {
    if (_current != null) {
      return _current!;
    }
    final packageInfo = await PackageInfo.fromPlatform();
    print("Current packageName >>>>>>$packageInfo.packageName");
    switch (packageInfo.packageName) {
      case "com.arun.app.staging":
        _current = EnvironmentType.staging;
        break;
      case "com.example.app_flavour":
        _current = EnvironmentType.prod;
        break;
      default:
        _current = EnvironmentType.dev;
    }
    return _current!;
  }
}
