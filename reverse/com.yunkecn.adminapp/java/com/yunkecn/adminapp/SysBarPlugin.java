package com.yunkecn.adminapp;
public class SysBarPlugin extends com.getcapacitor.Plugin {

    public SysBarPlugin()
    {
        return;
    }

    public void getTopInset(com.getcapacitor.PluginCall p6)
    {
        androidx.appcompat.app.AppCompatActivity v0 = this.getActivity();
        if (v0 != null) {
            android.view.WindowInsets v1_3 = v0.getWindow().getDecorView().getRootWindowInsets();
            if (v1_3 != null) {
                int v2_3 = Math.max(v1_3.getInsets(android.view.WindowInsets$Type.statusBars()).top, v1_3.getInsets(android.view.WindowInsets$Type.displayCutout()).top);
                com.getcapacitor.JSObject v3_4 = new com.getcapacitor.JSObject();
                v3_4.put("top", v2_3);
                p6.resolve(v3_4);
                return;
            } else {
                p6.resolve(new com.getcapacitor.JSObject());
                return;
            }
        } else {
            p6.reject("activity unavailable");
            return;
        }
    }
}
