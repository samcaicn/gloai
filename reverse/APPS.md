# 手机 App 反编译归档

来源：真机 `192.168.1.5:37131` 拉取的云客系 APK。APK 二进制按 `.gitignore` 保留本地不入库。
反编译工具：Python + androguard DAD，逐 dex 输出 Java 级等价代码（类名/方法名/字符串/控制流保留，非原始源码）。

| 目录（包名） | 业务类数 | APK(MB) | 主要包 |
|---|---:|---:|---|
| [`com.dianming.phoneapp/`](com.dianming.phoneapp/README.md) | 16815 | 60.6 | `com/yunke/helper` |
| [`com.yunke.aiassistance/`](com.yunke.aiassistance/README.md) | 500 | 26.3 | `com/yunke/auxiliary` |
| [`com.yunke.aioutbound/`](com.yunke.aioutbound/README.md) | 2221 | 138.4 | `com/yunke/aioutbound` |
| [`com.yunke.aivoicerecorder/`](com.yunke.aivoicerecorder/README.md) | 169 | 7.4 | `com/yunke/aivoicerecorder` |
| [`com.yunke.dialer/`](com.yunke.dialer/README.md) | 7 | 97.9 | `com/yunke/enterprisep` |
| [`com.yunke.douyin/`](com.yunke.douyin/README.md) | 306 | 24.2 | `com/yunke/enterprise` |
| [`com.yunke.enterprisep/`](com.yunke.enterprisep/README.md) | 497 | 74.8 | `com/yunke/module_auxiliary` |
| [`com.yunke.oppo.voip/`](com.yunke.oppo.voip/README.md) | 135 | 6.8 | `com/yunke/enterprise` |
| [`com.yunke.phonebridge/`](com.yunke.phonebridge/README.md) | 14 | 12.0 | `com/yunke/phonebridge` |
| [`com.yunke.qq/`](com.yunke.qq/README.md) | 43 | 22.8 | `com/yunke/enterprisep` |
| [`com.yunke.shenlanvoice/`](com.yunke.shenlanvoice/README.md) | 189 | 7.7 | `com/yunke/shenlanvoice` |
| [`com.yunke.versioncontrol/`](com.yunke.versioncontrol/README.md) | 525 | 8.8 | `com/yunke/versioncontrol` |
| [`com.yunke.whats.app/`](com.yunke.whats.app/README.md) | 116 | 34.9 | `com/yunke/util` |
| [`com.yunke.whats4b/`](com.yunke.whats4b/README.md) | 454 | 33.0 | `com/yunke/whats4b` |
| [`com.yunke.yunxiaozhi/`](com.yunke.yunxiaozhi/README.md) | 194 | 3.8 | `com/yunke/yunxiaozhi` |
| [`com.yunkecn.adminapp/`](com.yunkecn.adminapp/README.md) | 11 | 4.7 | `com/yunkecn/adminapp` |

导播台 `com.xucm.testlive` 单独归档在 [`yunke/`](yunke/README.md)（9521 类）。
评论采集借鉴结论见 [`reports/COMMENT_CAPTURE_BORROW.md`](reports/COMMENT_CAPTURE_BORROW.md)。
