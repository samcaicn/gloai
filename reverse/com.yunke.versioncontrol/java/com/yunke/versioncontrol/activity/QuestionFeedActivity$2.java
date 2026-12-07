package com.yunke.versioncontrol.activity;
 class QuestionFeedActivity$2 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.activity.QuestionFeedActivity this$0;

    public QuestionFeedActivity$2(com.yunke.versioncontrol.activity.QuestionFeedActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        java.util.Map v3 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccount(this.this$0);
        java.util.HashMap v4_1 = new java.util.HashMap();
        v4_1.put("companyCode", ((String) v3.get("company")));
        v4_1.put("userId", ((String) v3.get("userId")));
        v4_1.put("phone", ((String) v3.get("userId")));
        v4_1.put("imei", ((String) v3.get("imei")));
        int v1_6 = new StringBuilder();
        int v2_10 = com.yunke.versioncontrol.activity.QuestionFeedActivity.access$000(this.this$0).getText().toString();
        if (!android.text.TextUtils.isEmpty(com.yunke.versioncontrol.utils.PhoneUtil.getSysTemDevice())) {
            java.util.HashMap v5_3 = new StringBuilder();
            v5_3.append(com.yunke.versioncontrol.utils.PhoneUtil.getSysTemDevice());
            v5_3.append("机型问题:");
            v1_6.append(v5_3.toString());
        }
        v1_6.append(v2_10);
        v4_1.put("content", v1_6.toString());
        java.util.HashMap v5_6 = new java.util.HashMap();
        if ((com.yunke.versioncontrol.activity.QuestionFeedActivity.access$100(this.this$0) != null) && (com.yunke.versioncontrol.activity.QuestionFeedActivity.access$100(this.this$0).size() > 0)) {
            int v2_3 = 0;
            while (v2_3 < com.yunke.versioncontrol.activity.QuestionFeedActivity.access$100(this.this$0).size()) {
                java.io.FileOutputStream v6_14 = ((String) com.yunke.versioncontrol.activity.QuestionFeedActivity.access$100(this.this$0).get(v2_3));
                if (!v6_14.equals("add")) {
                    int v9_1;
                    String v7_15 = new android.graphics.BitmapFactory$Options();
                    v7_15.inJustDecodeBounds = 1;
                    android.graphics.BitmapFactory.decodeFile(v6_14, v7_15);
                    int v9_0 = v7_15.outHeight;
                    android.graphics.Bitmap v10_0 = v7_15.outWidth;
                    if ((v9_0 <= 1280) && (v10_0 <= 720)) {
                        v9_1 = 1;
                    } else {
                        v9_1 = Math.round((((float) v9_0) / ((float) 1280)));
                        android.graphics.Bitmap v10_3 = Math.round((((float) v10_0) / ((float) 720)));
                        if (v9_1 >= v10_3) {
                            v9_1 = v10_3;
                        }
                    }
                    v7_15.inSampleSize = v9_1;
                    v7_15.inJustDecodeBounds = 0;
                    android.graphics.Bitmap v10_4 = android.graphics.BitmapFactory.decodeFile(v6_14, v7_15);
                    try {
                        String v7_3;
                        String v7_2 = new android.media.ExifInterface(v6_14).getAttributeInt("Orientation", 1);
                    } catch (java.io.IOException) {
                        v7_3 = 0;
                        if (v7_3 != null) {
                            android.graphics.Matrix v15_1 = new android.graphics.Matrix();
                            v15_1.postRotate(((float) v7_3));
                            v10_4 = android.graphics.Bitmap.createBitmap(v10_4, 0, 0, v10_4.getWidth(), v10_4.getHeight(), v15_1, 1);
                        }
                        String v7_6 = new java.io.File(v6_14);
                        try {
                            if (!v7_6.exists()) {
                                v7_6.getParentFile().mkdirs();
                            }
                            v10_4.compress(android.graphics.Bitmap$CompressFormat.JPEG, 30, new java.io.FileOutputStream(v7_6));
                            java.io.FileOutputStream v6_4 = v7_6.getPath();
                            String v7_7 = com.yunke.versioncontrol.activity.QuestionFeedActivity.access$200();
                            android.graphics.Bitmap$CompressFormat v8_5 = new StringBuilder("compressImagePath:");
                            v8_5.append(v6_4);
                            com.elvishew.xlog.XLog$Log.d(v7_7, v8_5.toString());
                            String v7_9 = new StringBuilder("images");
                            v7_9.append(v2_3);
                            v5_6.put(v7_9.toString(), new java.io.File(v6_4));
                        } catch (Exception) {
                        }
                    }
                    if (v7_2 != 6) {
                        if (v7_2 != 3) {
                            if (v7_2 != 8) {
                            } else {
                                v7_3 = 270;
                            }
                        } else {
                            v7_3 = 180;
                        }
                    } else {
                        v7_3 = 90;
                    }
                }
                v2_3++;
            }
        }
        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.activity.QuestionFeedActivity$2$1(this));
        com.yunke.versioncontrol.net.OkHttpHelper.postByOkhttpUtils("https://ykphone.yunkecn.com/yunkeCellPhone/system/feedback", v3, v4_1, v5_6, "images", 500, new com.yunke.versioncontrol.activity.QuestionFeedActivity$2$2(this));
        return;
    }
}
