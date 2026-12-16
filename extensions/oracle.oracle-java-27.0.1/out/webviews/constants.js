"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.jdkDownloaderConstants = void 0;
var jdkDownloaderConstants;
(function (jdkDownloaderConstants) {
    jdkDownloaderConstants.ORACLE_JDK_RELEASES_BASE_URL = `https://java.oraclecloud.com/currentJavaReleases`;
    jdkDownloaderConstants.ORACLE_JDK_BASE_DOWNLOAD_URL = `https://download.oracle.com/java`;
    jdkDownloaderConstants.ORACLE_JDK_FALLBACK_VERSIONS = [
        { version: '27', isLts: false },
        { version: '25', isLts: true }
    ];
    jdkDownloaderConstants.OPEN_JDK_VERSION_DOWNLOAD_LINKS = {
        "27": "https://download.java.net/java/GA/jdk27.0.1.1/c3a705caf5044be8aa0b09e62be69b20/4/GPL/openjdk-27.0.1.1"
    };
})(jdkDownloaderConstants || (exports.jdkDownloaderConstants = jdkDownloaderConstants = {}));
//# sourceMappingURL=constants.js.map