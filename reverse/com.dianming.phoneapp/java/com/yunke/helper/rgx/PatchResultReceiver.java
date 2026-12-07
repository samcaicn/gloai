package com.yunke.helper.rgx;
public class PatchResultReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "PatchResultReceiver";

    public PatchResultReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if ("com.yunke.helper.tinker.PATCH_RESULT".equals(p5.getAction())) {
            String v0_7 = p5.getBooleanExtra("patch_success", 0);
            String v1_1 = p5.getStringExtra("patch_version");
            if (v1_1 == null) {
                v1_1 = "未知版本";
            }
            p5.getStringExtra("patch_path");
            if (v0_7 == null) {
                android.widget.Toast.makeText(p4, "补丁加载失败，请检查日志", 1).show();
            } else {
                String v0_3 = new StringBuilder();
                v0_3.append("补丁加载成功，版本: ");
                v0_3.append(v1_1);
                android.widget.Toast.makeText(p4, v0_3.toString(), 1).show();
                if (com.tencent.tinker.lib.tinker.Tinker.isTinkerInstalled()) {
                    com.tencent.tinker.lib.tinker.Tinker.with(p4).isTinkerLoaded();
                }
                return;
            }
        }
        return;
    }
}
