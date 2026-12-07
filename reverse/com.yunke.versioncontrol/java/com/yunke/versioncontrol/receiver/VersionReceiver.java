package com.yunke.versioncontrol.receiver;
public class VersionReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "VersionReceiver";

    public VersionReceiver()
    {
        return;
    }

    public static synthetic String access$000()
    {
        return com.yunke.versioncontrol.receiver.VersionReceiver.TAG;
    }

    private void handlePackageAdded(android.content.Intent p3)
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.receiver.VersionReceiver$2(this, p3));
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if (p5 != null) {
            String v4_0 = p5.getAction();
            if (!android.text.TextUtils.isEmpty(v4_0)) {
                com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_1 = com.yunke.versioncontrol.receiver.VersionReceiver.TAG;
                com.yunke.versioncontrol.receiver.VersionReceiver$1 v1_8 = new StringBuilder("version control onReceive:");
                v1_8.append(v4_0);
                com.elvishew.xlog.XLog$Log.v(v0_1, v1_8.toString());
                v4_0.getClass();
                com.yunke.versioncontrol.receiver.VersionReceiver$1 v1_1 = -1;
                switch (v4_0.hashCode()) {
                    case -810471698:
                        if (v4_0.equals("android.intent.action.PACKAGE_REPLACED")) {
                            v1_1 = 0;
                        } else {
                        }
                        break;
                    case 525384130:
                        if (v4_0.equals("android.intent.action.PACKAGE_REMOVED")) {
                            v1_1 = 1;
                        } else {
                        }
                        break;
                    case 1046419300:
                        if (v4_0.equals("com.yunke.enterprisep.unBind")) {
                            v1_1 = 2;
                        } else {
                        }
                        break;
                    case 1544582882:
                        if (v4_0.equals("android.intent.action.PACKAGE_ADDED")) {
                            v1_1 = 3;
                        } else {
                        }
                        break;
                    case 1580442797:
                        if (v4_0.equals("android.intent.action.PACKAGE_FULLY_REMOVED")) {
                            v1_1 = 4;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v1_1) {
                    case 0:
                    case 3:
                        this.handlePackageAdded(p5);
                        break;
                    case 1:
                    case 4:
                        String v4_7 = p5.getDataString();
                        com.yunke.versioncontrol.receiver.VersionReceiver$1 v1_3 = new StringBuilder();
                        v1_3.append(p5.toString());
                        v1_3.append(" uninstall app: ");
                        v1_3.append(v4_7);
                        com.elvishew.xlog.XLog$Log.d(v0_1, v1_3.toString());
                        if (!android.text.TextUtils.isEmpty(v4_7)) {
                            com.yunke.versioncontrol.manager.YunkeThreadManager.getSingleDbThreadPool().execute(new com.yunke.versioncontrol.receiver.VersionReceiver$1(this, v4_7, p5));
                            return;
                        }
                    case 2:
                        com.elvishew.xlog.XLog$Log.v(v0_1, "version control onReceive BROADCAST_DEVICE_UNBIND");
                        return;
                    default:
                }
            } else {
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.receiver.VersionReceiver.TAG, "version control onReceive: invalid action.");
                return;
            }
        }
        return;
    }
}
