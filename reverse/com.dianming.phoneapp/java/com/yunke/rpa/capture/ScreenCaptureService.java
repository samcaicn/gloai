package com.yunke.rpa.capture;
public final class ScreenCaptureService extends android.app.IntentService {
    public static final com.yunke.rpa.capture.ScreenCaptureService$Companion e;
    private android.media.ImageReader a;
    private android.hardware.display.VirtualDisplay b;
    private com.yunke.rpa.capture.ScreenCaptureIntent c;
    private android.media.projection.MediaProjection d;

    static ScreenCaptureService()
    {
        com.yunke.rpa.capture.ScreenCaptureService.e = new com.yunke.rpa.capture.ScreenCaptureService$Companion(0);
        return;
    }

    public ScreenCaptureService()
    {
        super(com.yunke.rpa.capture.ScreenCaptureService.getName());
        return;
    }

    public static final synthetic void a(com.yunke.rpa.capture.ScreenCaptureService p0, String p1, String p2, int p3, int p4, String p5, String p6, String p7, String p8, int p9)
    {
        p0.d(p1, p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    private final android.graphics.Bitmap b()
    {
        int v2_2 = com.yunke.util.g.e(1);
        android.graphics.Bitmap$Config v3_0 = com.yunke.util.g.d(1);
        java.nio.ByteBuffer v4_4 = this.getSystemService("media_projection");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        java.nio.ByteBuffer v4_0 = ((android.media.projection.MediaProjectionManager) v4_4);
        android.graphics.Bitmap v5_3 = this.c;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("resultIntent");
            v5_3 = 0;
        }
        android.graphics.Bitmap v5_4 = v5_3.f();
        String v8_0 = this.c;
        if (v8_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("resultIntent");
            v8_0 = 0;
        }
        String v8_1;
        int v6_3 = v8_0.e();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
        java.nio.ByteBuffer v4_1 = v4_0.getMediaProjection(v5_4, v6_3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mediaProjectionManager.g…Intent.intent!!\n        )");
        this.d = v4_1;
        int v1_2 = android.media.ImageReader.newInstance(v2_2, v3_0, 1, 2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "newInstance(\n           …         0x1, 2\n        )");
        this.a = v1_2;
        int v1_3 = this.d;
        if (v1_3 != 0) {
            v8_1 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mMediaProjection");
            v8_1 = 0;
        }
        int v10 = com.blankj.utilcode.util.g1.i();
        int v11 = com.blankj.utilcode.util.g1.g();
        int v12 = com.blankj.utilcode.util.g1.f();
        int v1_5 = this.a;
        if (v1_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
            v1_5 = 0;
        }
        int v1_6 = v8_1.createVirtualDisplay("mediaprojection", v10, v11, v12, 16, v1_5.getSurface(), 0, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "mMediaProjection.createV…           null\n        )");
        this.b = v1_6;
        try {
            int v1_8;
            Thread.sleep(100);
            int v1_7 = this.a;
        } catch (Exception) {
            v1_8 = 0;
            try {
                if (v1_8 == 0) {
                    Thread.sleep(200);
                    android.graphics.Bitmap$Config v3_4 = this.a;
                    if (v3_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
                        v3_4 = 0;
                    }
                    v1_8 = v3_4.acquireLatestImage();
                }
            } catch (Exception) {
            }
            if (v1_8 == 0) {
                return 0;
            } else {
                int v2_6 = v1_8.getPlanes()[0];
                java.nio.ByteBuffer v4_5 = v2_6.getBuffer();
                v4_5.position(0);
                android.graphics.Bitmap v5_7 = v2_6.getPixelStride();
                int v2_0 = (v2_6.getRowStride() - (v1_8.getWidth() * v5_7));
                android.graphics.Bitmap v5_2 = android.graphics.Bitmap.createBitmap((v1_8.getWidth() + (v2_0 / v5_7)), v1_8.getHeight(), android.graphics.Bitmap$Config.ARGB_8888);
                v5_2.copyPixelsFromBuffer(v4_5);
                if (v2_0 != 0) {
                    v5_2 = android.graphics.Bitmap.createBitmap(v5_2, 0, 0, v1_8.getWidth(), v1_8.getHeight());
                }
                return v5_2;
            }
        }
        if (v1_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
            v1_7 = 0;
        }
        v1_8 = v1_7.acquireLatestImage();
    }

    private final boolean c(String p3, String p4, String p5)
    {
        java.util.Date v4_1;
        int v3_6 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendInformationDao().wechatFriendInfoQueryByFriendWxId(p3, p4, p5);
        if (v3_6 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v3_6.getSyncTime();
        }
        if (v4_1 == null) {
            return 1;
        } else {
            long v0_1 = new java.util.Date().getTime();
            int v3_1 = v3_6.getSyncTime();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            if ((v0_1 - v3_1.getTime()) <= 3600000) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final void d(String p4, String p5, int p6, int p7, String p8, String p9, String p10, String p11, int p12)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            String v1_12 = new StringBuilder();
            v1_12.append("上传的URL:");
            v1_12.append(p11);
            com.yunke.util.LogUtils.a.c(v1_12.toString());
            com.yunke.common.net.request.TaskCompleteBody v0_2 = new StringBuilder();
            v0_2.append("--------LZH---- key");
            v0_2.append(p4);
            v0_2.append("  cusId");
            v0_2.append(p5);
            v0_2.append("  doStatus");
            v0_2.append(p6);
            v0_2.append("  cusStatus");
            v0_2.append(p7);
            v0_2.append(" userWxId$");
            v0_2.append(p8);
            v0_2.append("  cusWxId");
            v0_2.append(p9);
            v0_2.append("  headImage");
            v0_2.append(p11);
            v0_2.append("   cusIsFriend");
            v0_2.append(p12);
            v0_2.append("    cusWxNickName  ");
            v0_2.append(p10);
            com.yunke.util.j.c("wxz", v0_2.toString());
            com.yunke.common.net.request.TaskCompleteBody v6_7 = new com.yunke.common.net.request.TaskCompleteBody().taskKey(p4).userId(com.yunke.common.i.d().getUserId()).setCusId(p5).doStatus(p6).setCusStatus(p7).setCusIsFriend(p12).setUserWxId(p8).setCusWxId(p9).setCusWxNickName(p10).setCusWxHeadImg(p11);
            com.yunke.common.net.d.with().O0(v6_7).enqueue(new com.yunke.rpa.capture.ScreenCaptureService$pushLzhAssociated$1(this, p4, p5, v6_7));
            return;
        } else {
            return;
        }
    }

    private final void e(android.graphics.Bitmap p4, android.graphics.Rect p5, String p6, String p7)
    {
        android.graphics.Bitmap$CompressFormat v0_0 = p5.left;
        java.io.File v1_0 = p5.top;
        String v4_6 = android.graphics.Bitmap.createBitmap(p4, v0_0, v1_0, (p5.right - v0_0), (p5.bottom - v1_0));
        String v5_1 = new java.io.File(this.getExternalCacheDir(), "avatar");
        if (!v5_1.exists()) {
            v5_1.mkdirs();
        }
        android.graphics.Bitmap$CompressFormat v0_4 = new StringBuilder();
        v0_4.append(p6);
        v0_4.append("WXZSPLIT");
        v0_4.append(p7);
        v0_4.append(".png");
        java.io.File v1_5 = new java.io.File(v5_1, v0_4.toString());
        String v5_3 = new java.io.FileOutputStream(v1_5);
        v4_6.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v5_3);
        v5_3.flush();
        v5_3.close();
        String v4_1 = this.b;
        String v5_4 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
            v4_1 = 0;
        }
        v4_1.release();
        String v4_3 = this.a;
        if (v4_3 != null) {
            v5_4 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
        }
        v5_4.close();
        String v4_5 = v1_5.getAbsolutePath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "newFile.absolutePath");
        this.j(p6, p7, v4_5);
        return;
    }

    private final String g(android.graphics.Bitmap p3, String p4, String p5)
    {
        android.graphics.Bitmap$CompressFormat v0_2 = new java.io.File(this.getExternalCacheDir(), p4);
        if (!v0_2.exists()) {
            v0_2.mkdirs();
        }
        String v4_4 = new java.io.File(v0_2, p5);
        String v5_2 = new java.io.FileOutputStream(v4_4);
        p3.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v5_2);
        v5_2.flush();
        v5_2.close();
        String v3_1 = this.b;
        String v5_3 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
            v3_1 = 0;
        }
        v3_1.release();
        String v3_3 = this.a;
        if (v3_3 != null) {
            v5_3 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
        }
        v5_3.close();
        String v3_5 = v4_4.getAbsolutePath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "newFile.absolutePath");
        return v3_5;
    }

    private final void h(android.graphics.Bitmap p4, android.graphics.Rect p5, String p6, String p7, String p8)
    {
        if (this.c(p6, p7, p8)) {
            android.graphics.Bitmap$CompressFormat v0_6 = p5.left;
            java.io.File v1_5 = p5.top;
            String v4_1 = android.graphics.Bitmap.createBitmap(p4, v0_6, v1_5, (p5.right - v0_6), (p5.bottom - v1_5));
            String v5_2 = new java.io.File(this.getExternalCacheDir(), "avatar");
            if (!v5_2.exists()) {
                v5_2.mkdirs();
            }
            android.graphics.Bitmap$CompressFormat v0_4 = new StringBuilder();
            v0_4.append(p7);
            v0_4.append("WXZSPLIT");
            v0_4.append(p8);
            v0_4.append(".png");
            java.io.File v1_4 = new java.io.File(v5_2, v0_4.toString());
            String v5_4 = new java.io.FileOutputStream(v1_4);
            v4_1.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v5_4);
            v5_4.flush();
            v5_4.close();
            String v4_2 = this.b;
            String v5_5 = 0;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
                v4_2 = 0;
            }
            v4_2.release();
            String v4_4 = this.a;
            if (v4_4 != null) {
                v5_5 = v4_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
            }
            v5_5.close();
            String v4_6 = v1_4.getAbsolutePath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "newFile.absolutePath");
            this.k(p6, p7, p8, v4_6);
        }
        return;
    }

    private final void i(android.graphics.Bitmap p13, android.graphics.Rect p14, String p15, String p16, int p17, int p18, String p19, String p20, String p21, int p22)
    {
        String v0_0 = p14.left;
        com.yunke.rpa.capture.ScreenCaptureService$saveWechatHead$1 v1_0 = p14.top;
        retrofit2.Call v13_8 = android.graphics.Bitmap.createBitmap(p13, v0_0, v1_0, (p14.right - v0_0), (p14.bottom - v1_0));
        com.yunke.common.net.g v14_1 = new java.io.File(this.getExternalCacheDir(), "head");
        if (!v14_1.exists()) {
            v14_1.mkdirs();
        }
        String v0_3 = System.currentTimeMillis();
        java.io.File v2_2 = new StringBuilder();
        v2_2.append("__");
        v2_2.append(v0_3);
        v2_2.append(".png");
        java.io.File v2_4 = new java.io.File(v14_1, v2_2.toString());
        com.yunke.common.net.g v14_3 = new java.io.FileOutputStream(v2_4);
        v13_8.compress(android.graphics.Bitmap$CompressFormat.PNG, 100, v14_3);
        v14_3.flush();
        v14_3.close();
        retrofit2.Call v13_1 = this.b;
        com.yunke.common.net.g v14_4 = 0;
        if (v13_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
            v13_1 = 0;
        }
        v13_1.release();
        retrofit2.Call v13_3 = this.a;
        if (v13_3 != null) {
            v14_4 = v13_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
        }
        v14_4.close();
        com.yunke.common.net.g v14_7 = v2_4.getAbsolutePath();
        String v0_8 = new StringBuilder();
        v0_8.append("newFile.absolutePath:  ");
        v0_8.append(v14_7);
        com.yunke.util.LogUtils.a.c(v0_8.toString());
        ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_4.getName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("*/*"), v2_4))).enqueue(new com.yunke.rpa.capture.ScreenCaptureService$saveWechatHead$1(v2_4, this, p15, p16, p17, p18, p19, p20, p21, p22));
        return;
    }

    private final void j(String p3, String p4, String p5)
    {
        com.yunke.repository.db.dao.AddressBookFriendDao v0_0 = com.yunke.repository.db.AppDB.Companion;
        if (v0_0.get(this).getAddressBookFriendDao().addressBookInfoQuery(p3, p4) == null) {
            com.yunke.repository.db.table.AddressBookFriendModel v1_4 = new com.yunke.repository.db.table.AddressBookFriendModel();
            v1_4.setAvatarLocalPath(p5);
            v1_4.setFriendNickName(p4);
            v1_4.setFriendPhoneRemark(p3);
            v0_0.get(this).getAddressBookFriendDao().addressBookFriendInsert(v1_4);
            return;
        } else {
            v0_0.get(this).getAddressBookFriendDao().addressBookUpdateInfo(p5, p3, p4);
            return;
        }
    }

    private final void k(String p9, String p10, String p11, String p12)
    {
        com.yunke.repository.db.AppDB$Companion v0 = com.yunke.repository.db.AppDB.Companion;
        String v7 = v0.get(this).getWechatFriendInformationDao().wechatFriendInformationCheck(p9, p10, p11);
        if ((v7 != null) && ((!android.text.TextUtils.isEmpty(v7)) && ((!android.text.TextUtils.isEmpty(p12)) && (!android.text.TextUtils.isEmpty(p12))))) {
            v0.get(this).getWechatFriendInformationDao().wechatFriendInformationUpdateAvatarLocalPath(p12, new java.util.Date(), p9, p10, v7);
        }
        return;
    }

    public final void f(android.graphics.Bitmap p5, android.graphics.Rect p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "bitmap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "mode");
        com.yunke.repository.db.table.AppInstanceModel v7_1 = ((com.yunke.repository.db.table.AppInstanceModel) com.yunke.util.GsonUtils.a.a(p7, com.yunke.repository.db.table.AppInstanceModel));
        if ((v7_1 == null) || (v7_1.getAccount().length() <= 0)) {
            com.yunke.util.LogUtils.a.c("---model异常---");
            return;
        } else {
            try {
                String v0_4 = p6.left;
                long v1_0 = p6.top;
                com.yunke.repository.db.dao.AppInstanceDao v5_2 = android.graphics.Bitmap.createBitmap(p5, v0_4, v1_0, (p6.right - v0_4), (p6.bottom - v1_0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "avatarBitmap");
                String v0_5 = v7_1.getAccount();
                long v1_1 = System.currentTimeMillis();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append(v0_5);
                v3_1.append(v1_1);
                v3_1.append(".png");
                v7_1.setAvatarUrl(this.g(v5_2, "appInstance", v3_1.toString()));
                v7_1.getAvatarUrl();
                com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao().safeInsertAppInstanceModel(v7_1);
                return;
            } catch (Exception) {
                com.yunke.repository.db.AppDB.Companion.get(this).getAppInstanceDao().safeInsertAppInstanceModel(v7_1);
                return;
            }
        }
    }

    protected void onHandleIntent(android.content.Intent p14)
    {
        if (p14 != null) {
            android.graphics.Rect v2_8 = p14.getIntExtra("type", 0);
            String v4_6 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
            if (v4_6.a() != null) {
                int v5_2;
                int v5_0 = v4_6.a();
                int v6_0 = 0;
                if (v5_0 == 0) {
                    v5_2 = 0;
                } else {
                    v5_2 = v5_0.h();
                }
                if (v5_2 != 0) {
                    String v4_2;
                    String v4_1 = v4_6.a();
                    if (v4_1 == null) {
                        v4_2 = 0;
                    } else {
                        v4_2 = v4_1.h();
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                    this.c = v4_2;
                    if (v4_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("resultIntent");
                        v4_2 = 0;
                    }
                    if (v4_2.f() == -1) {
                        String v4_5 = this.b();
                        if (this.b == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
                        }
                        int v5_7 = this.b;
                        if (v5_7 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVirtualDisplay");
                            v5_7 = 0;
                        }
                        v5_7.release();
                        if (this.a == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
                        }
                        int v5_9 = this.a;
                        if (v5_9 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mImageReader");
                            v5_9 = 0;
                        }
                        v5_9.close();
                        if (this.d == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mMediaProjection");
                        }
                        int v5_11 = this.d;
                        if (v5_11 != 0) {
                            v6_0 = v5_11;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mMediaProjection");
                        }
                        v6_0.stop();
                        if (v4_5 != null) {
                            if (v2_8 == 1) {
                                android.graphics.Rect v2_9 = v4_5;
                                String v3_11 = p14.getStringExtra("userId");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_11, "null cannot be cast to non-null type kotlin.String");
                                String v4_8 = p14.getStringExtra("wechatId");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8, "null cannot be cast to non-null type kotlin.String");
                                int v5_15 = p14.getStringExtra("friendsWechatId");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_15, "null cannot be cast to non-null type kotlin.String");
                                String v1_10 = ((android.graphics.Rect) p14.getParcelableExtra("rect"));
                                if (v1_10 != null) {
                                    this.h(v2_9, v1_10, v3_11, v4_8, v5_15);
                                }
                            } else {
                                if (v2_8 == 2) {
                                    android.graphics.Rect v2_11 = v4_5;
                                    String v3_13 = p14.getStringExtra("friendPhoneRemark");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_13, "null cannot be cast to non-null type kotlin.String");
                                    String v4_10 = p14.getStringExtra("nikeName");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_10, "null cannot be cast to non-null type kotlin.String");
                                    String v1_1 = ((android.graphics.Rect) p14.getParcelableExtra("rect"));
                                    if (v1_1 != null) {
                                        this.e(v2_11, v1_1, v3_13, v4_10);
                                        return;
                                    }
                                } else {
                                    String v9 = "";
                                    if (v2_8 == 3) {
                                        android.graphics.Rect v2_2 = ((android.graphics.Rect) p14.getParcelableExtra("rect"));
                                        if (v2_2 != null) {
                                            int v6_2 = p14.getStringExtra("key");
                                            String v7_2 = p14.getStringExtra("cusId");
                                            String v8_0 = p14.getIntExtra("doStatus", 2);
                                            int v5_1 = p14.getIntExtra("cusStatus", 1);
                                            int v10_3 = p14.getIntExtra("cusIsFriend", 0);
                                            String v3_1 = p14.getStringExtra("userWxId");
                                            String v11_1 = p14.getStringExtra("cusWxId");
                                            String v1_2 = p14.getStringExtra("cusWxNickName");
                                            if (v6_2 == 0) {
                                                v6_2 = "";
                                            }
                                            if (v7_2 == null) {
                                                v7_2 = "";
                                            }
                                            if (v3_1 == null) {
                                                v3_1 = "";
                                            }
                                            if (v11_1 == null) {
                                                v11_1 = "";
                                            }
                                            if (v1_2 != null) {
                                                v9 = v1_2;
                                            }
                                            this.i(v4_5, v2_2, v6_2, v7_2, v8_0, v5_1, v3_1, v11_1, v9, v10_3);
                                            return;
                                        }
                                    } else {
                                        if (v2_8 == 4) {
                                            android.graphics.Rect v2_4 = ((android.graphics.Rect) p14.getParcelableExtra("rect"));
                                            if (v2_4 != null) {
                                                String v1_4 = p14.getStringExtra("model");
                                                if (!android.text.TextUtils.isEmpty(v1_4)) {
                                                    if (v1_4 != null) {
                                                        v9 = v1_4;
                                                    }
                                                    this.f(v4_5, v2_4, v9);
                                                    return;
                                                }
                                            }
                                        } else {
                                            String v1_5 = System.currentTimeMillis();
                                            String v3_7 = new StringBuilder();
                                            v3_7.append("__");
                                            v3_7.append(v1_5);
                                            v3_7.append(".png");
                                            String v1_7 = v3_7.toString();
                                            android.graphics.Rect v2_6 = new StringBuilder();
                                            v2_6.append("xxxxxxxx");
                                            v2_6.append(v1_7);
                                            this.g(v4_5, "screenCapture", v2_6.toString());
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
