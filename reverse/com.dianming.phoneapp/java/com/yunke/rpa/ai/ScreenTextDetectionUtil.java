package com.yunke.rpa.ai;
public final class ScreenTextDetectionUtil {
    private static final float COORDINATE_SCALE_FACTOR = 16448;
    private static final float IMAGE_SCALE_FACTOR = 16448;
    public static final com.yunke.rpa.ai.ScreenTextDetectionUtil INSTANCE = None;
    private static final int JPEG_QUALITY = 80;
    private static final float MAX_HEIGHT = 17530;
    private static final boolean USE_PNG_FORMAT = True;

    static ScreenTextDetectionUtil()
    {
        com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE = new com.yunke.rpa.ai.ScreenTextDetectionUtil();
        return;
    }

    private ScreenTextDetectionUtil()
    {
        return;
    }

    public static final synthetic String access$buildQueryPrompt(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, com.yunke.repository.model.ScreenQueryRegion p2, boolean p3, String p4, boolean p5, com.yunke.rpa.ai.TextMatchMode p6, String p7)
    {
        return p0.buildQueryPrompt(p1, p2, p3, p4, p5, p6, p7);
    }

    public static final synthetic Object access$getBitMapWithNewApiAdvanced(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, android.content.Context p3, com.yunke.repository.model.ScreenQueryRegion p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11)
    {
        return p0.getBitMapWithNewApiAdvanced(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public static final synthetic Object access$getNewAiPositionAdvanced(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, String p5, boolean p6, String p7, com.yunke.rpa.ai.TextMatchMode p8, String p9, int p10, long p11, kotlin.coroutines.Continuation p13)
    {
        return p0.getNewAiPositionAdvanced(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p13);
    }

    public static final synthetic Object access$getNewAiPositionWithTimeoutAdvanced(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, String p5, boolean p6, String p7, com.yunke.rpa.ai.TextMatchMode p8, String p9, kotlin.coroutines.Continuation p10)
    {
        return p0.getNewAiPositionWithTimeoutAdvanced(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public static final synthetic Object access$showOrHide(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.showOrHide(p1, p2);
    }

    private final String buildCommonNotes()
    {
        return "注意：\n1. 坐标格式[左上角x,左上角y,右下角x,右下角y]，图片已按高度限制1000像素等比例缩放\n2. 必须返回标准JSON数组格式，不要将JSON对象作为字符串放在数组中\n3. 正确格式：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}]\n4. 错误格式：[\"{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}\"]\n5. 只返回JSON或\'未找到指定文字\'";
    }

    private final String buildConstraintText(boolean p1)
    {
        if (p1 == null) {
            return "重要约束：\n1. 必须严格按照指定文字进行识别，不能返回相似或相近的文字\n2. 如果屏幕上没有完全匹配的目标文字，必须返回\"未找到指定文字\"\n3. 绝对禁止返回不匹配的文字坐标\n4. label字段必须是屏幕上实际显示的文字，不能编造\n5. bbox_2d以目标文字本身所在范围为基准，允许四周保留几个像素的少量边距，但不要包含远离文字的空白、间距、图标或其它元素";
        } else {
            return "重要说明：\n1. 根据图片描述找到最相似的元素即可\n2. label字段填写实际看到的文字内容\n3. 如果完全找不到相关元素，返回\"未找到指定文字\"";
        }
    }

    private final String buildMatchStrategyDescription(String p3, com.yunke.rpa.ai.TextMatchMode p4)
    {
        StringBuilder v4_4 = com.yunke.rpa.ai.ScreenTextDetectionUtil$WhenMappings.a[p4.ordinal()];
        if (v4_4 == 1) {
            StringBuilder v4_12 = new StringBuilder();
            v4_12.append("精确显示\'");
            v4_12.append(p3);
            v4_12.append("\'文字的元素，必须完全匹配");
            return v4_12.toString();
        } else {
            if (v4_4 == 2) {
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("包含\'");
                v4_2.append(p3);
                v4_2.append("\'文字的元素");
                return v4_2.toString();
            } else {
                if (v4_4 == 3) {
                    StringBuilder v4_6 = new StringBuilder();
                    v4_6.append("以\'");
                    v4_6.append(p3);
                    v4_6.append("\'开头的元素");
                    return v4_6.toString();
                } else {
                    if (v4_4 == 4) {
                        StringBuilder v4_8 = new StringBuilder();
                        v4_8.append("以\'");
                        v4_8.append(p3);
                        v4_8.append("\'结尾的元素");
                        return v4_8.toString();
                    } else {
                        if (v4_4 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            StringBuilder v4_10 = new StringBuilder();
                            v4_10.append("匹配\'");
                            v4_10.append(p3);
                            v4_10.append("\'正则的元素");
                            return v4_10.toString();
                        }
                    }
                }
            }
        }
    }

    private final String buildNotFoundPrompt()
    {
        return "如果两步都没找到任何内容，返回：未找到指定文字";
    }

    private final String buildPopupCheckStep()
    {
        return "第一步：检查明显弹窗（半透明遮罩、独立窗口），找到关闭按钮返回：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"按钮文字\", \"type\": \"popup_close\"}]";
    }

    private final String buildPopupCloseStep()
    {
        return "第二步：没找到目标则检查明显弹窗，找到关闭按钮返回：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"按钮文字\", \"type\": \"popup_close\"}]";
    }

    private final String buildQueryPrompt(String p10, com.yunke.repository.model.ScreenQueryRegion p11, boolean p12, String p13, boolean p14, com.yunke.rpa.ai.TextMatchMode p15, String p16)
    {
        String v0_4;
        if (p13.length() <= 0) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        String v2_1 = v0_4;
        if (v2_1 == null) {
            p13 = this.buildTextSearchDescription(p10, p15);
        }
        String v0_2;
        String v11_1 = this.buildStepByStepPrompt(p13, v2_1, p11, p12, p14, p15, p10);
        if (v2_1 == null) {
            v0_2 = "文字搜索";
        } else {
            v0_2 = "图片元素搜索";
        }
        String v12_1;
        if (p12 == null) {
            v12_1 = "关闭";
        } else {
            v12_1 = "开启";
        }
        String v14_1;
        if (p14 == null) {
            v14_1 = "否";
        } else {
            v14_1 = "是";
        }
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("构建查询提示语，搜索类型：");
        v1_2.append(v0_2);
        v1_2.append("，原始文字：");
        v1_2.append(p10);
        v1_2.append("，文本匹配模式：");
        v1_2.append(p15);
        v1_2.append("，目标描述：");
        v1_2.append(p13);
        v1_2.append("，弹窗检测：");
        v1_2.append(v12_1);
        v1_2.append("，弹窗优先：");
        v1_2.append(v14_1);
        com.yunke.util.j.a(p16, v1_2.toString());
        String v10_7 = new StringBuilder();
        v10_7.append("完整提示语：");
        v10_7.append(v11_1);
        com.yunke.util.j.a(p16, v10_7.toString());
        return v11_1;
    }

    static synthetic String buildQueryPrompt$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p1, String p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, String p5, boolean p6, com.yunke.rpa.ai.TextMatchMode p7, String p8, int p9, Object p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 1;
        }
        if ((p9 & 8) != 0) {
            p5 = "";
        }
        if ((p9 & 16) != 0) {
            p6 = 1;
        }
        if ((p9 & 32) != 0) {
            p7 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p9 & 64) != 0) {
            p8 = "ai图像识别";
        }
        return p1.buildQueryPrompt(p2, p3, p4, p5, p6, p7, p8);
    }

    private final String buildStepByStepPrompt(String p11, boolean p12, com.yunke.repository.model.ScreenQueryRegion p13, boolean p14, boolean p15, com.yunke.rpa.ai.TextMatchMode p16, String p17)
    {
        if (!p14) {
            String v11_1 = this.buildStepDescription("任务", p13, p11, p12, p16, p17);
            String v13_1 = this.buildSuccessFormat(p12);
            String v12_2 = this.buildConstraintText(p12);
            String v2_0 = this.buildCommonNotes();
            String v4_2 = new StringBuilder();
            v4_2.append("\n");
            v4_2.append(v11_1);
            v4_2.append("\n找到返回：");
            v4_2.append(v13_1);
            v4_2.append("\n没找到返回：未找到指定文字\n\n");
            v4_2.append(v12_2);
            v4_2.append("\n\n");
            v4_2.append(v2_0);
            v4_2.append("\n            ");
            return kotlin.text.StringsKt.trimIndent(v4_2.toString());
        } else {
            if (!p15) {
                String v11_9 = this.buildStepDescription("第一步", p13, p11, p12, p16, p17);
                String v13_2 = this.buildTargetFoundPrompt();
                String v4_5 = this.buildPopupCloseStep();
                String v5_2 = this.buildNotFoundPrompt();
                String v12_3 = this.buildConstraintText(p12);
                String v6_3 = this.buildCommonNotes();
                StringBuilder v7_4 = new StringBuilder();
                v7_4.append("\n第一步：");
                v7_4.append(v11_9);
                v7_4.append("\n");
                v7_4.append(v13_2);
                v7_4.append("\n\n");
                v7_4.append(v4_5);
                v7_4.append("\n\n");
                v7_4.append(v5_2);
                v7_4.append("\n\n");
                v7_4.append(v12_3);
                v7_4.append("\n\n");
                v7_4.append(v6_3);
                v7_4.append("\n                ");
                return kotlin.text.StringsKt.trimIndent(v7_4.toString());
            } else {
                String v11_13 = kotlin.text.StringsKt.removePrefix(this.buildStepDescription("", p13, p11, p12, p16, p17), "：");
                String v13_5 = new StringBuilder();
                v13_5.append("第二步：如果第一步没找到弹窗，");
                v13_5.append(v11_13);
                String v11_14 = v13_5.toString();
                String v13_6 = this.buildPopupCheckStep();
                String v4_0 = this.buildTargetFoundPrompt();
                String v5_0 = this.buildNotFoundPrompt();
                String v12_1 = this.buildConstraintText(p12);
                String v6_0 = this.buildCommonNotes();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("\n");
                v7_1.append(v13_6);
                v7_1.append("\n\n");
                v7_1.append(v11_14);
                v7_1.append("\n");
                v7_1.append(v4_0);
                v7_1.append("\n\n");
                v7_1.append(v5_0);
                v7_1.append("\n\n");
                v7_1.append(v12_1);
                v7_1.append("\n\n");
                v7_1.append(v6_0);
                v7_1.append("\n                ");
                return kotlin.text.StringsKt.trimIndent(v7_1.toString());
            }
        }
    }

    static synthetic String buildStepByStepPrompt$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p8, String p9, boolean p10, com.yunke.repository.model.ScreenQueryRegion p11, boolean p12, boolean p13, com.yunke.rpa.ai.TextMatchMode p14, String p15, int p16, Object p17)
    {
        if ((p16 & 16) != 0) {
            p13 = 1;
        }
        if ((p16 & 32) != 0) {
            p14 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        String v7;
        if ((p16 & 64) == 0) {
            v7 = p15;
        } else {
            v7 = "";
        }
        return p8.buildStepByStepPrompt(p9, p10, p11, p12, p13, p14, v7);
    }

    private final String buildStepDescription(String p2, com.yunke.repository.model.ScreenQueryRegion p3, String p4, boolean p5, com.yunke.rpa.ai.TextMatchMode p6, String p7)
    {
        if (p5 == null) {
            String v3_2 = p3.getPromptText();
            String v4_1 = this.buildMatchStrategyDescription(p7, p6);
            StringBuilder v5_4 = new StringBuilder();
            v5_4.append(p2);
            v5_4.append("：");
            v5_4.append(v3_2);
            v5_4.append(v4_1);
            return v5_4.toString();
        } else {
            String v3_1 = p3.getPromptText();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append(p2);
            v5_2.append("：");
            v5_2.append(v3_1);
            v5_2.append("符合\'");
            v5_2.append(p4);
            v5_2.append("\'描述的元素（图标、文字或按钮）");
            return v5_2.toString();
        }
    }

    private final String buildSuccessFormat(boolean p1)
    {
        if (p1 == null) {
            return "[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"找到的实际文字\", \"type\": \"text\"}]";
        } else {
            return "[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"找到的实际文字\", \"type\": \"element\"}]";
        }
    }

    private final String buildTargetFoundPrompt()
    {
        return "找到目标以JSON格式输出bbox坐标:：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"实际文字\", \"type\": \"text\"}]";
    }

    private final String buildTextSearchDescription(String p4, com.yunke.rpa.ai.TextMatchMode p5)
    {
        StringBuilder v5_5 = com.yunke.rpa.ai.ScreenTextDetectionUtil$WhenMappings.a[p5.ordinal()];
        if (v5_5 != 1) {
            if (v5_5 == 2) {
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("包含");
                v5_1.append(p4);
                v5_1.append("的文字");
                p4 = v5_1.toString();
            } else {
                if (v5_5 == 3) {
                    StringBuilder v5_4 = new StringBuilder();
                    v5_4.append("以");
                    v5_4.append(p4);
                    v5_4.append("开头的文字");
                    return v5_4.toString();
                } else {
                    if (v5_5 == 4) {
                        StringBuilder v5_7 = new StringBuilder();
                        v5_7.append("以");
                        v5_7.append(p4);
                        v5_7.append("结尾的文字");
                        return v5_7.toString();
                    } else {
                        if (v5_5 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            StringBuilder v5_9 = new StringBuilder();
                            v5_9.append("匹配正则");
                            v5_9.append(p4);
                            v5_9.append("的文字");
                            return v5_9.toString();
                        }
                    }
                }
            }
        }
        return p4;
    }

    private final float calculateHeightBasedScaleFactor(int p6, int p7, String p8)
    {
        if (((float) p7) > 1148846080) {
            float v1_1 = (((float) p7) / 1148846080);
            int v2_3 = ((int) (((float) p6) / v1_1));
            int v0_3 = ((int) (((float) p7) / v1_1));
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("原始图片尺寸");
            v3_1.append(p6);
            v3_1.append("x");
            v3_1.append(p7);
            v3_1.append("，基于高度限制计算缩放因子：");
            v3_1.append(v1_1);
            v3_1.append("，缩放后尺寸：");
            v3_1.append(v2_3);
            v3_1.append("x");
            v3_1.append(v0_3);
            com.yunke.util.j.a(p8, v3_1.toString());
            return v1_1;
        } else {
            String v6_4 = new StringBuilder();
            v6_4.append("原始图片高度");
            v6_4.append(p7);
            v6_4.append("已经满足要求，不需要缩放");
            com.yunke.util.j.a(p8, v6_4.toString());
            return 1065353216;
        }
    }

    static synthetic float calculateHeightBasedScaleFactor$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, int p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = "ai图像识别";
        }
        return p0.calculateHeightBasedScaleFactor(p1, p2, p3);
    }

    private final String convertImageToBase64(String p1, String p2)
    {
        return ((String) this.convertImageToBase64WithScaleFactor(p1, p2).component1());
    }

    static synthetic String convertImageToBase64$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.convertImageToBase64(p1, p2);
    }

    private final kotlin.Pair convertImageToBase64WithScaleFactor(String p26, String p27)
    {
        if (new java.io.File(p26).exists()) {
            java.io.File v10_0 = android.graphics.BitmapFactory.decodeFile(p26);
            if (v10_0 != null) {
                kotlin.Pair v1_5 = v10_0.getWidth();
                Float v2_3 = v10_0.getHeight();
                int v3_3 = new StringBuilder();
                v3_3.append("原始图片尺寸：");
                v3_3.append(v1_5);
                v3_3.append("x");
                v3_3.append(v2_3);
                com.yunke.util.j.a(p27, v3_3.toString());
                try {
                    kotlin.Pair v1_45;
                    float v12 = this.calculateHeightBasedScaleFactor(v10_0.getWidth(), v10_0.getHeight(), p27);
                    int v13 = ((int) (((float) v10_0.getWidth()) / v12));
                    int v14 = ((int) (((float) v10_0.getHeight()) / v12));
                    kotlin.Pair v1_40 = new StringBuilder();
                    v1_40.append("基于高度限制的缩放因子：");
                    v1_40.append(v12);
                    v1_40.append("，缩放后图片尺寸：");
                    v1_40.append(v13);
                    v1_40.append("x");
                    v1_40.append(v14);
                    com.yunke.util.j.a(p27, v1_40.toString());
                    float v15 = v12 cmp 1065353216;
                } catch (String v0_13) {
                    int v17 = 1065353216;
                    String v0_23 = v0_13.getMessage();
                    kotlin.Pair v1_30 = new StringBuilder();
                    v1_30.append("图片转换base64异常：");
                    v1_30.append(v0_23);
                    com.yunke.util.j.a(p27, v1_30.toString());
                    kotlin.Pair v1_21 = new kotlin.Pair(0, Float.valueOf(v17));
                }
                if (v15 != 0) {
                    v1_45 = android.graphics.Bitmap.createScaledBitmap(v10_0, v13, v14, 1);
                } else {
                    v1_45 = v10_0;
                }
                Float v2_16 = new java.io.ByteArrayOutputStream();
                int v3_5 = android.graphics.Bitmap$CompressFormat.PNG;
                v1_45.compress(v3_5, 100, v2_16);
                v17 = 1065353216;
                try {
                    StringBuilder v5_4 = new kotlin.Triple(v3_5, "image/png", "无损");
                    android.graphics.Bitmap$CompressFormat v9_3 = ((android.graphics.Bitmap$CompressFormat) v5_4.component1());
                    int v3_8 = ((String) v5_4.component2());
                    int v4_6 = ((String) v5_4.component3());
                    StringBuilder v5_5 = v2_16.toByteArray();
                    try {
                        android.graphics.Bitmap v18_1 = v3_8;
                        try {
                            android.graphics.Bitmap v19 = v1_45;
                            try {
                                String v0_2 = new StringBuilder();
                                v0_2.append("_scaled_debug");
                                v0_2.append(".png");
                                int v23 = v4_6;
                                String v16 = v2_16;
                                int v24 = v5_5;
                                android.graphics.Bitmap v22 = v18_1;
                                String v8_1 = v19;
                                Float v2_0 = v0_2.toString();
                                android.graphics.Bitmap v18_0 = v10_0;
                                v10_0 = new java.io.File;
                                try {
                                    java.io.File v10_1 = v10_0(kotlin.text.StringsKt.replace$default(p26, ".webp", v2_0, 0, 4, 0));
                                    String v0_8 = new java.io.FileOutputStream(v10_1);
                                    v8_1.compress(v9_3, 100, v0_8);
                                    v0_8.close();
                                    String v0_9 = v10_1.getAbsolutePath();
                                    kotlin.Pair v1_7 = new StringBuilder();
                                    v1_7.append("调试图片已保存：");
                                    v1_7.append(v0_9);
                                    com.yunke.util.j.a(p27, v1_7.toString());
                                } catch (String v0_5) {
                                    String v0_11 = v0_5.getMessage();
                                    kotlin.Pair v1_9 = new StringBuilder();
                                    v1_9.append("保存调试图片失败：");
                                    v1_9.append(v0_11);
                                    com.yunke.util.j.a(p27, v1_9.toString());
                                }
                                if (v15 != 0) {
                                    v8_1.recycle();
                                } else {
                                }
                                v18_0.recycle();
                                v16.close();
                                String v0_15 = android.util.Base64.encodeToString(v24, 2);
                                kotlin.Pair v1_11 = new StringBuilder();
                                v1_11.append("data:");
                                v1_11.append(v22);
                                v1_11.append(";base64,");
                                v1_11.append(v0_15);
                                String v0_16 = v1_11.toString();
                                Float v2_6 = v18_0.getWidth();
                                int v3_4 = v18_0.getHeight();
                                int v4_1 = v0_16.length();
                                StringBuilder v5_2 = new StringBuilder();
                                v5_2.append("图片处理完成 - 格式：");
                                v5_2.append("PNG");
                                v5_2.append("，原始尺寸：");
                                v5_2.append(v2_6);
                                v5_2.append("x");
                                v5_2.append(v3_4);
                                v5_2.append("，缩放因子：");
                                v5_2.append(v12);
                                v5_2.append("，缩放后尺寸：");
                                v5_2.append(v13);
                                v5_2.append("x");
                                v5_2.append(v14);
                                v5_2.append("，压缩：");
                                v5_2.append(v23);
                                v5_2.append("，base64长度：");
                                v5_2.append(v4_1);
                                com.yunke.util.j.a(p27, v5_2.toString());
                                v1_21 = new kotlin.Pair(v0_16, Float.valueOf(v12));
                            } catch (String v0_5) {
                                v16 = v2_0;
                                v23 = 4;
                                v24 = 0;
                                v22 = v18_0;
                                v8_1 = v19;
                                v18_0 = v10_0;
                            }
                        } catch (String v0_5) {
                            v8_1 = v1_45;
                            v16 = v2_16;
                            v23 = v4_6;
                            v24 = v5_5;
                            v22 = v18_1;
                        }
                    } catch (String v0_5) {
                        v8_1 = v1_45;
                        v16 = v2_16;
                        v22 = v3_8;
                        v23 = v4_6;
                        v24 = v5_5;
                    }
                } catch (String v0_13) {
                }
            } else {
                kotlin.Pair v1_23 = new StringBuilder();
                v1_23.append("无法解码图片文件：");
                v1_23.append(p26);
                com.yunke.util.j.a(p27, v1_23.toString());
                return new kotlin.Pair(0, Float.valueOf(1065353216));
            }
        } else {
            kotlin.Pair v1_26 = new StringBuilder();
            v1_26.append("图片文件不存在：");
            v1_26.append(p26);
            com.yunke.util.j.a(p27, v1_26.toString());
            return new kotlin.Pair(0, Float.valueOf(1065353216));
        }
        return v1_21;
    }

    static synthetic kotlin.Pair convertImageToBase64WithScaleFactor$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.convertImageToBase64WithScaleFactor(p1, p2);
    }

    private final String extractCoordinatesFromText(String p13, String p14)
    {
        com.yunke.util.j.a(p14, "尝试从描述性文字中提取坐标");
        String v1_40 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*\\]"), p13, 0, 2, 0);
        if (v1_40 == null) {
            String v1_23 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\{\\s*[\'\"]?bbox_2d[\'\"]?\\s*:\\s*\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*\\]\\s*\\}"), p13, 0, 2, 0);
            if (v1_23 == null) {
                String v13_18 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.map(kotlin.text.Regex.findAll$default(new kotlin.text.Regex("(\\d+(?:\\.\\d+)?)"), p13, 0, 2, 0), com.yunke.rpa.ai.ScreenTextDetectionUtil$a.a));
                if (v13_18.size() >= 2) {
                    if (v13_18.size() < 4) {
                        if (v13_18.size() >= 2) {
                            String v1_34 = ((Number) v13_18.get(0)).floatValue();
                            String v13_22 = ((Number) v13_18.get(1)).floatValue();
                            String v2_10 = (v1_34 - 1084227584);
                            float v3_5 = (v13_22 - 1084227584);
                            String v1_35 = (v1_34 + 1084227584);
                            String v13_23 = (v13_22 + 1084227584);
                            StringBuilder v4_6 = new StringBuilder();
                            v4_6.append("[{\"bbox_2d\": [");
                            v4_6.append(v2_10);
                            v4_6.append(", ");
                            v4_6.append(v3_5);
                            v4_6.append(", ");
                            v4_6.append(v1_35);
                            v4_6.append(", ");
                            v4_6.append(v13_23);
                            v4_6.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                            String v13_24 = v4_6.toString();
                            String v1_37 = new StringBuilder();
                            v1_37.append("从2个数字提取中心点坐标：");
                            v1_37.append(v13_24);
                            com.yunke.util.j.a(p14, v1_37.toString());
                            return v13_24;
                        }
                    } else {
                        String v1_39 = v13_18.get(0);
                        String v2_13 = v13_18.get(1);
                        float v3_7 = v13_18.get(2);
                        String v13_25 = v13_18.get(3);
                        StringBuilder v4_8 = new StringBuilder();
                        v4_8.append("[{\"bbox_2d\": [");
                        v4_8.append(v1_39);
                        v4_8.append(", ");
                        v4_8.append(v2_13);
                        v4_8.append(", ");
                        v4_8.append(v3_7);
                        v4_8.append(", ");
                        v4_8.append(v13_25);
                        v4_8.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                        String v13_1 = v4_8.toString();
                        String v1_2 = new StringBuilder();
                        v1_2.append("从数字序列提取4个坐标：");
                        v1_2.append(v13_1);
                        com.yunke.util.j.a(p14, v1_2.toString());
                        return v13_1;
                    }
                }
                com.yunke.util.j.a(p14, "无法从描述性文字中提取有效坐标");
                return 0;
            } else {
                String v13_5 = Float.parseFloat(((String) v1_23.getGroupValues().get(1)));
                String v1_7 = Float.parseFloat(((String) v1_23.getGroupValues().get(2)));
                String v2_1 = (v13_5 - 1084227584);
                float v3_0 = (v1_7 - 1084227584);
                String v13_6 = (v13_5 + 1084227584);
                String v1_8 = (v1_7 + 1084227584);
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("[{\"bbox_2d\": [");
                v4_2.append(v2_1);
                v4_2.append(", ");
                v4_2.append(v3_0);
                v4_2.append(", ");
                v4_2.append(v13_6);
                v4_2.append(", ");
                v4_2.append(v1_8);
                v4_2.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                String v13_7 = v4_2.toString();
                String v1_10 = new StringBuilder();
                v1_10.append("从对象格式提取坐标：");
                v1_10.append(v13_7);
                com.yunke.util.j.a(p14, v1_10.toString());
                return v13_7;
            }
        } else {
            String v13_11 = Float.parseFloat(((String) v1_40.getGroupValues().get(1)));
            String v2_6 = Float.parseFloat(((String) v1_40.getGroupValues().get(2)));
            float v3_4 = Float.parseFloat(((String) v1_40.getGroupValues().get(3)));
            String v1_16 = Float.parseFloat(((String) v1_40.getGroupValues().get(4)));
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append("[{\"bbox_2d\": [");
            v4_4.append(v13_11);
            v4_4.append(", ");
            v4_4.append(v2_6);
            v4_4.append(", ");
            v4_4.append(v3_4);
            v4_4.append(", ");
            v4_4.append(v1_16);
            v4_4.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
            String v13_12 = v4_4.toString();
            String v1_19 = new StringBuilder();
            v1_19.append("从数组格式提取坐标：");
            v1_19.append(v13_12);
            com.yunke.util.j.a(p14, v1_19.toString());
            return v13_12;
        }
    }

    static synthetic String extractCoordinatesFromText$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.extractCoordinatesFromText(p1, p2);
    }

    private final String extractJsonFromResponse(String p6, String p7)
    {
        String v1_9 = new StringBuilder();
        v1_9.append("开始解析AI响应内容：");
        v1_9.append(p6);
        com.yunke.util.j.a(p7, v1_9.toString());
        String v1_6 = kotlin.text.Regex.find$default(new kotlin.text.Regex("```json\\s*([\\s\\S]*?)\\s*```"), p6, 0, 2, 0);
        if (v1_6 == null) {
            String v1_10 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\\{[\\s\\S]*?\\}\\s*\\]"), p6, 0, 2, 0);
            if (v1_10 == null) {
                String v1_13 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\{[^}]*?\"bbox_2d\"[^}]*?\\}"), p6, 0, 2, 0);
                if (v1_13 == null) {
                    String v1_14 = this.extractCoordinatesFromText(p6, p7);
                    if (v1_14 == null) {
                        if (!this.isNotFoundResponse(p6)) {
                            com.yunke.util.j.a(p7, "未找到有效的坐标信息");
                            return 0;
                        } else {
                            com.yunke.util.j.a(p7, "AI明确表示未找到指定文字");
                            return 0;
                        }
                    } else {
                        String v6_8 = new StringBuilder();
                        v6_8.append("从描述性文字中提取坐标：");
                        v6_8.append(v1_14);
                        com.yunke.util.j.a(p7, v6_8.toString());
                        return v1_14;
                    }
                } else {
                    String v6_12 = kotlin.text.StringsKt.trim(v1_13.getValue()).toString();
                    String v1_16 = new StringBuilder();
                    v1_16.append("[");
                    v1_16.append(v6_12);
                    v1_16.append("]");
                    String v6_14 = v1_16.toString();
                    String v1_18 = new StringBuilder();
                    v1_18.append("提取包含bbox_2d的对象并包装为数组：");
                    v1_18.append(v6_14);
                    com.yunke.util.j.a(p7, v1_18.toString());
                    return v6_14;
                }
            } else {
                String v6_17 = kotlin.text.StringsKt.trim(v1_10.getValue()).toString();
                String v1_22 = new StringBuilder();
                v1_22.append("直接提取JSON数组：");
                v1_22.append(v6_17);
                com.yunke.util.j.a(p7, v1_22.toString());
                return v6_17;
            }
        } else {
            String v6_22 = kotlin.text.StringsKt.trim(((String) v1_6.getGroupValues().get(1))).toString();
            String v1_1 = new StringBuilder();
            v1_1.append("从代码块中提取JSON：");
            v1_1.append(v6_22);
            com.yunke.util.j.a(p7, v1_1.toString());
            return v6_22;
        }
    }

    static synthetic String extractJsonFromResponse$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.extractJsonFromResponse(p1, p2);
    }

    public static synthetic Object findTextInBottomHalf$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p5 = 1;
        }
        if ((p12 & 8) != 0) {
            p6 = "";
        }
        if ((p12 & 16) != 0) {
            p7 = 1;
        }
        if ((p12 & 32) != 0) {
            p8 = "ai图像识别";
        }
        if ((p12 & 64) != 0) {
            p9 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        return p2.findTextInBottomHalf(p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public static synthetic Object findTextInLeftHalf$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p5 = 1;
        }
        if ((p12 & 8) != 0) {
            p6 = "";
        }
        if ((p12 & 16) != 0) {
            p7 = 1;
        }
        if ((p12 & 32) != 0) {
            p8 = "ai图像识别";
        }
        if ((p12 & 64) != 0) {
            p9 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        return p2.findTextInLeftHalf(p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public static synthetic Object findTextInRegion$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, com.yunke.repository.model.ScreenQueryRegion p5, boolean p6, String p7, boolean p8, String p9, com.yunke.rpa.ai.TextMatchMode p10, String p11, kotlin.coroutines.Continuation p12, int p13, Object p14)
    {
        if ((p13 & 8) != 0) {
            p6 = 1;
        }
        if ((p13 & 16) != 0) {
            p7 = "";
        }
        if ((p13 & 32) != 0) {
            p8 = 1;
        }
        if ((p13 & 64) != 0) {
            p9 = "ai图像识别";
        }
        if ((p13 & 128) != 0) {
            p10 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p13 & 256) != 0) {
            p11 = "";
        }
        return p2.findTextInRegion(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public static synthetic Object findTextInRightHalf$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p5 = 1;
        }
        if ((p12 & 8) != 0) {
            p6 = "";
        }
        if ((p12 & 16) != 0) {
            p7 = 1;
        }
        if ((p12 & 32) != 0) {
            p8 = "ai图像识别";
        }
        if ((p12 & 64) != 0) {
            p9 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        return p2.findTextInRightHalf(p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public static synthetic Object findTextInTopHalf$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p5 = 1;
        }
        if ((p12 & 8) != 0) {
            p6 = "";
        }
        if ((p12 & 16) != 0) {
            p7 = 1;
        }
        if ((p12 & 32) != 0) {
            p8 = "ai图像识别";
        }
        if ((p12 & 64) != 0) {
            p9 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        return p2.findTextInTopHalf(p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public static synthetic Object findTextOnScreen$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, android.content.Context p4, boolean p5, String p6, boolean p7, String p8, com.yunke.rpa.ai.TextMatchMode p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p5 = 1;
        }
        if ((p12 & 8) != 0) {
            p6 = "";
        }
        if ((p12 & 16) != 0) {
            p7 = 1;
        }
        if ((p12 & 32) != 0) {
            p8 = "ai图像识别";
        }
        if ((p12 & 64) != 0) {
            p9 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        return p2.findTextOnScreen(p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    private final java.util.List fixCoordinatesOrder(java.util.List p13, String p14)
    {
        if (p13.size() == 4) {
            String v0_6 = ((Number) p13.get(0)).floatValue();
            String v1_3 = ((Number) p13.get(1)).floatValue();
            float v2_3 = ((Number) p13.get(2)).floatValue();
            float v3_3 = ((Number) p13.get(3)).floatValue();
            float v4 = Math.min(v0_6, v2_3);
            float v5 = Math.max(v0_6, v2_3);
            float v6 = Math.min(v1_3, v3_3);
            float v7 = Math.max(v1_3, v3_3);
            java.util.List v8_2 = kotlin.collections.CollectionsKt.listOf(new Float[] {Float.valueOf(v4), Float.valueOf(v6), Float.valueOf(v5), Float.valueOf(v7)}));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_2, p13)) {
                String v13_3 = new StringBuilder();
                v13_3.append("坐标顺序已修正：原始[");
                v13_3.append(v0_6);
                v13_3.append(", ");
                v13_3.append(v1_3);
                v13_3.append(", ");
                v13_3.append(v2_3);
                v13_3.append(", ");
                v13_3.append(v3_3);
                v13_3.append("] -> 修正后[");
                v13_3.append(v4);
                v13_3.append(", ");
                v13_3.append(v6);
                v13_3.append(", ");
                v13_3.append(v5);
                v13_3.append(", ");
                v13_3.append(v7);
                v13_3.append("]");
                com.yunke.util.j.a(p14, v13_3.toString());
            }
            return v8_2;
        } else {
            return p13;
        }
    }

    static synthetic java.util.List fixCoordinatesOrder$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.fixCoordinatesOrder(p1, p2);
    }

    private final java.util.List fixMalformedJsonArray(String p13, String p14)
    {
        StringBuilder v0_10 = new StringBuilder();
        v0_10.append("尝试修复错误的JSON数组格式：");
        v0_10.append(p13);
        com.yunke.util.j.a(p14, v0_10.toString());
        StringBuilder v0_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"(\\{.*?\\})\"\\s*\\]"), p13, 0, 2, 0);
        if (v0_5 != null) {
            StringBuilder v0_12 = ((String) v0_5.getGroupValues().get(1));
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("从错误格式中提取JSON对象：");
            v5_2.append(v0_12);
            com.yunke.util.j.a(p14, v5_2.toString());
            try {
                StringBuilder v0_13 = this.parseJsonObjectToCoordinate(new org.json.JSONObject(v0_12), 1, p14);
            } catch (StringBuilder v0_14) {
                StringBuilder v0_15 = v0_14.getMessage();
                StringBuilder v5_7 = new StringBuilder();
                v5_7.append("解析提取的JSON对象失败：");
                v5_7.append(v0_15);
                com.yunke.util.j.a(p14, v5_7.toString());
            }
            if (v0_13 != null) {
                com.yunke.util.j.a(p14, "成功修复并解析错误格式的JSON");
                return kotlin.collections.CollectionsKt.listOf(v0_13);
            }
        }
        StringBuilder v0_18 = new kotlin.text.Regex("\"bbox_2d\"\\s*:\\s*\\[([^\\]]+)\\]");
        StringBuilder v5_10 = new kotlin.text.Regex("\"label\"\\s*:\\s*\"([^\"]+)\"");
        String v6_4 = new kotlin.text.Regex("\"type\"\\s*:\\s*\"([^\"]+)\"");
        StringBuilder v0_19 = kotlin.text.Regex.find$default(v0_18, p13, 0, 2, 0);
        StringBuilder v5_11 = kotlin.text.Regex.find$default(v5_10, p13, 0, 2, 0);
        java.util.List v13_10 = kotlin.text.Regex.find$default(v6_4, p13, 0, 2, 0);
        if (v0_19 != null) {
            StringBuilder v0_25;
            String v6_6 = ((String) v0_19.getGroupValues().get(1));
            if (v5_11 == null) {
                v0_25 = "AI识别结果";
            } else {
                StringBuilder v0_23 = v5_11.getGroupValues();
                if (v0_23 == null) {
                } else {
                    v0_25 = ((String) v0_23.get(1));
                    if (v0_25 == null) {
                    }
                }
            }
            java.util.List v13_13;
            if (v13_10 == null) {
                v13_13 = "text";
            } else {
                java.util.List v13_11 = v13_10.getGroupValues();
                if (v13_11 == null) {
                } else {
                    v13_13 = ((String) v13_11.get(1));
                    if (v13_13 == null) {
                    }
                }
            }
            kotlin.Triple v2_13 = new StringBuilder();
            v2_13.append("通过正则提取 - bbox: [");
            v2_13.append(v6_6);
            v2_13.append("], label: ");
            v2_13.append(v0_25);
            v2_13.append(", type: ");
            v2_13.append(v13_13);
            com.yunke.util.j.a(p14, v2_13.toString());
            kotlin.Triple v2_2 = kotlin.text.StringsKt.split$default(v6_6, new String[] {","}), 0, 0, 6, 0);
            java.util.ArrayList v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_2, 10));
            kotlin.Triple v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                v3_1.add(Float.valueOf(Float.parseFloat(kotlin.text.StringsKt.trim(((String) v2_3.next())).toString())));
            }
            if (v3_1.size() == 4) {
                com.yunke.util.j.a(p14, "成功通过正则修复JSON格式");
                return kotlin.collections.CollectionsKt.listOf(new kotlin.Triple(v3_1, v13_13, v0_25));
            }
        }
        com.yunke.util.j.a(p14, "修复错误JSON数组格式失败");
        return 0;
    }

    private final Object getBitMapWithNewApiAdvanced(String p25, String p26, android.content.Context p27, com.yunke.repository.model.ScreenQueryRegion p28, boolean p29, String p30, boolean p31, String p32, com.yunke.rpa.ai.TextMatchMode p33, String p34, kotlin.coroutines.Continuation p35)
    {
        com.yunke.rpa.ai.ScreenTextDetectionUtil$b v7_0;
        String v4_0 = p31;
        String v5_1 = p32;
        if (!(p35 instanceof com.yunke.rpa.ai.ScreenTextDetectionUtil$b)) {
            v7_0 = new com.yunke.rpa.ai.ScreenTextDetectionUtil$b(this, p35);
        } else {
            v7_0 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$b) p35);
            String v8_0 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$b) p35).m;
            if ((v8_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.ai.ScreenTextDetectionUtil$b) p35).m = (v8_0 - -2147483648);
            }
        }
        com.yunke.repository.model.ScreenQueryRegion v2_0;
        String v10_1;
        String v14_4;
        String v14_5;
        StringBuilder v13_1;
        String v5_2;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v12_1;
        String v3_1;
        String v3_2;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v15_1;
        String v8_3;
        String v5_5;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v12_4;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v15_2;
        StringBuilder v13_7;
        String v9_2;
        com.yunke.repository.model.ScreenQueryRegion v6_0;
        Object v11_1;
        String v9_3;
        Object v11_2;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v1_5;
        Object v11_4;
        java.io.File v17;
        String v16_0;
        com.yunke.repository.model.ScreenQueryRegion v6_1 = v7_0.k;
        String v8_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v9_5 = v7_0.m;
        if (v9_5 == null) {
            String v9_8;
            v16_0 = 0;
            kotlin.ResultKt.throwOnFailure(v6_1);
            com.yunke.repository.model.ScreenQueryRegion v6_3 = p28.getDescription();
            if (!p29) {
                v9_8 = "关闭";
            } else {
                v9_8 = "开启";
            }
            String v10_9;
            if (!p31) {
                v10_9 = "否";
            } else {
                v10_9 = "是";
            }
            Object v11_9 = new StringBuilder();
            v11_9.append("开始获取屏幕文字位置（新API高级版），页面：");
            v11_9.append(p25);
            v11_9.append("，查找文字：");
            v11_9.append(p26);
            v11_9.append("，查询区域：");
            v11_9.append(v6_3);
            v11_9.append("，弹窗检测：");
            v11_9.append(v9_8);
            v11_9.append("，弹窗优先：");
            v11_9.append(v10_9);
            com.yunke.util.j.a(p32, v11_9.toString());
            if (p27 != null) {
                v7_0.a = this;
                v7_0.b = p26;
                v7_0.c = p27;
                v6_0 = p28;
                v7_0.d = p28;
                v9_2 = p30;
                v7_0.e = p30;
                v7_0.f = p32;
                v10_1 = p33;
                v7_0.g = p33;
                v7_0.h = p34;
                v7_0.i = p29;
                v7_0.j = p31;
                v7_0.m = 1;
                if (this.showOrHide(0, v7_0) != v8_2) {
                    v11_1 = p27;
                    v2_0 = p29;
                    v3_1 = p34;
                    v12_1 = this;
                    v15_1 = p26;
                    v7_0.a = v12_1;
                    v7_0.b = v15_1;
                    v7_0.c = v11_1;
                    v7_0.d = v6_0;
                    v7_0.e = v9_2;
                    v7_0.f = v5_1;
                    v7_0.g = v10_1;
                    v7_0.h = v3_1;
                    v7_0.i = v2_0;
                    v7_0.j = v4_0;
                    v7_0.m = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v8_2) {
                        v15_2 = v15_1;
                        v13_1 = v11_1;
                        v11_2 = v12_1;
                        com.yunke.rpa.ai.ScreenTextDetectionUtil v12_3 = com.yunke.rpa.capture.k.p(v13_1).m(v13_1, "aiImg.png");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "getInstance(mContext)\n  …Url(mContext,\"aiImg.png\")");
                        com.yunke.rpa.capture.k.p(v13_1).n(v12_3);
                        v7_0.a = v11_2;
                        v7_0.b = v15_2;
                        v7_0.c = v6_0;
                        v7_0.d = v9_2;
                        v7_0.e = v5_1;
                        v7_0.f = v10_1;
                        v7_0.g = v3_1;
                        v7_0.h = v12_3;
                        v7_0.i = v2_0;
                        v7_0.j = v4_0;
                        v7_0.m = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v8_2) {
                            v14_4 = v11_2;
                            v13_7 = v15_2;
                            v11_4 = v9_2;
                            v9_3 = v5_1;
                            v5_2 = v3_1;
                            v3_2 = v12_3;
                            v12_4 = v6_0;
                            v7_0.a = v14_4;
                            v7_0.b = v13_7;
                            v7_0.c = v12_4;
                            v7_0.d = v11_4;
                            v7_0.e = v9_3;
                            v7_0.f = v10_1;
                            v7_0.g = v5_2;
                            v7_0.h = v3_2;
                            v7_0.i = v2_0;
                            v7_0.j = v4_0;
                            v7_0.m = 4;
                            if (v14_4.showOrHide(1, v7_0) != v8_2) {
                                v17 = v5_2;
                                v1_5 = v8_2;
                                v5_5 = v10_1;
                                v8_3 = v14_4;
                                v14_5 = v4_0;
                                com.yunke.rpa.ai.ScreenTextDetectionUtil v15_7 = v9_3;
                                String v9_7 = v13_7;
                                StringBuilder v13_12 = v11_4;
                                Object v11_7 = v12_4;
                                com.yunke.rpa.ai.ScreenTextDetectionUtil v12_9 = v2_0;
                                String v10_8 = v3_2.getAbsolutePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_8, "imgFile.absolutePath");
                                com.yunke.repository.model.ScreenQueryRegion v2_3 = v16_0;
                                v7_0.a = v2_3;
                                v7_0.b = v2_3;
                                v7_0.c = v2_3;
                                v7_0.d = v2_3;
                                v7_0.e = v2_3;
                                v7_0.f = v2_3;
                                v7_0.g = v2_3;
                                v7_0.h = v2_3;
                                v7_0.m = 5;
                                com.yunke.repository.model.ScreenQueryRegion v2_5 = com.yunke.rpa.ai.ScreenTextDetectionUtil.getNewAiPositionAdvanced$default(v8_3, v9_7, v10_8, v11_7, v12_9, v13_12, v14_5, v15_7, v5_5, v17, 0, 0, v7_0, 1536, 0);
                                if (v2_5 != v1_5) {
                                    return v2_5;
                                }
                            } else {
                                v1_5 = v8_2;
                            }
                        }
                    }
                }
            } else {
                return 0;
            }
        } else {
            if (v9_5 == 1) {
                v16_0 = 0;
                com.yunke.rpa.ai.ScreenTextDetectionUtil v1_9 = v7_0.j;
                v2_0 = v7_0.i;
                v3_1 = ((String) v7_0.h);
                String v4_8 = ((com.yunke.rpa.ai.TextMatchMode) v7_0.g);
                v5_1 = ((String) v7_0.f);
                v9_2 = ((String) v7_0.e);
                String v10_0 = ((com.yunke.repository.model.ScreenQueryRegion) v7_0.d);
                v11_1 = ((android.content.Context) v7_0.c);
                v15_1 = ((String) v7_0.b);
                v12_1 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
                v6_0 = v10_0;
                v10_1 = v4_8;
                v4_0 = v1_9;
            } else {
                if (v9_5 == 2) {
                    v16_0 = 0;
                    com.yunke.rpa.ai.ScreenTextDetectionUtil v1_1 = v7_0.j;
                    v2_0 = v7_0.i;
                    v3_1 = ((String) v7_0.h);
                    String v4_2 = ((com.yunke.rpa.ai.TextMatchMode) v7_0.g);
                    v5_1 = ((String) v7_0.f);
                    v9_2 = ((String) v7_0.e);
                    String v10_4 = ((com.yunke.repository.model.ScreenQueryRegion) v7_0.d);
                    v13_1 = ((android.content.Context) v7_0.c);
                    v15_2 = ((String) v7_0.b);
                    v11_2 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v7_0.a);
                    kotlin.ResultKt.throwOnFailure(v6_1);
                    v6_0 = v10_4;
                    v10_1 = v4_2;
                    v4_0 = v1_1;
                } else {
                    if (v9_5 == 3) {
                        com.yunke.rpa.ai.ScreenTextDetectionUtil v1_2 = v7_0.j;
                        v2_0 = v7_0.i;
                        v3_2 = ((java.io.File) v7_0.h);
                        String v4_4 = ((String) v7_0.g);
                        String v5_4 = ((com.yunke.rpa.ai.TextMatchMode) v7_0.f);
                        v9_3 = ((String) v7_0.e);
                        com.yunke.rpa.ai.ScreenTextDetectionUtil v12_6 = ((String) v7_0.d);
                        StringBuilder v13_9 = ((com.yunke.repository.model.ScreenQueryRegion) v7_0.c);
                        String v10_6 = ((String) v7_0.b);
                        v16_0 = 0;
                        com.yunke.rpa.ai.ScreenTextDetectionUtil v15_5 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v7_0.a);
                        kotlin.ResultKt.throwOnFailure(v6_1);
                        v11_4 = v12_6;
                        v12_4 = v13_9;
                        v14_4 = v15_5;
                        v13_7 = v10_6;
                        v10_1 = v5_4;
                        v5_2 = v4_4;
                        v4_0 = v1_2;
                    } else {
                        if (v9_5 == 4) {
                            com.yunke.rpa.ai.ScreenTextDetectionUtil v1_6 = v7_0.j;
                            v2_0 = v7_0.i;
                            v3_2 = ((java.io.File) v7_0.h);
                            String v4_6 = ((String) v7_0.g);
                            v5_5 = ((com.yunke.rpa.ai.TextMatchMode) v7_0.f);
                            v9_3 = ((String) v7_0.e);
                            v11_4 = ((String) v7_0.d);
                            v12_4 = ((com.yunke.repository.model.ScreenQueryRegion) v7_0.c);
                            v13_7 = ((String) v7_0.b);
                            String v14_7 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v7_0.a);
                            kotlin.ResultKt.throwOnFailure(v6_1);
                            v14_5 = v1_6;
                            v1_5 = v8_2;
                            v8_3 = v14_7;
                            v17 = v4_6;
                            v16_0 = 0;
                        } else {
                            if (v9_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v6_1);
                                return v6_1;
                            }
                        }
                    }
                }
            }
        }
        return v1_5;
    }

    static synthetic Object getBitMapWithNewApiAdvanced$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p14, String p15, String p16, android.content.Context p17, com.yunke.repository.model.ScreenQueryRegion p18, boolean p19, String p20, boolean p21, String p22, com.yunke.rpa.ai.TextMatchMode p23, String p24, kotlin.coroutines.Continuation p25, int p26, Object p27)
    {
        com.yunke.repository.model.ScreenQueryRegion v6;
        if ((p26 & 8) == 0) {
            v6 = p18;
        } else {
            v6 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v7;
        if ((p26 & 16) == 0) {
            v7 = p19;
        } else {
            v7 = 1;
        }
        String v8;
        if ((p26 & 32) == 0) {
            v8 = p20;
        } else {
            v8 = "";
        }
        boolean v9;
        if ((p26 & 64) == 0) {
            v9 = p21;
        } else {
            v9 = 1;
        }
        String v10;
        if ((p26 & 128) == 0) {
            v10 = p22;
        } else {
            v10 = "ai图像识别";
        }
        com.yunke.rpa.ai.TextMatchMode v11;
        if ((p26 & 256) == 0) {
            v11 = p23;
        } else {
            v11 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        kotlin.coroutines.Continuation v13;
        String v4;
        String v3_1;
        com.yunke.rpa.ai.ScreenTextDetectionUtil v2_0;
        String v12;
        android.content.Context v5;
        if ((p26 & 512) == 0) {
            v12 = p24;
            v2_0 = p14;
            v3_1 = p15;
            v4 = p16;
            v5 = p17;
            v13 = p25;
        } else {
            v12 = "";
            v2_0 = p14;
            v4 = p16;
            v5 = p17;
            v13 = p25;
            v3_1 = p15;
        }
        return v2_0.getBitMapWithNewApiAdvanced(v3_1, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13);
    }

    private final Object getNewAiPositionAdvanced(String p22, String p23, com.yunke.repository.model.ScreenQueryRegion p24, boolean p25, String p26, boolean p27, String p28, com.yunke.rpa.ai.TextMatchMode p29, String p30, int p31, long p32, kotlin.coroutines.Continuation p34)
    {
        boolean v3_1;
        if (!(p34 instanceof com.yunke.rpa.ai.ScreenTextDetectionUtil$c)) {
            v3_1 = new com.yunke.rpa.ai.ScreenTextDetectionUtil$c(this, p34);
        } else {
            v3_1 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$c) p34);
            com.yunke.rpa.ai.TextMatchMode v4_4 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$c) p34).q;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.ai.ScreenTextDetectionUtil$c) p34).q = (v4_4 - -2147483648);
            }
        }
        int v9_0;
        com.yunke.rpa.ai.TextMatchMode v17_0;
        int v9_1;
        boolean v6_2;
        com.yunke.rpa.ai.TextMatchMode v17_1;
        Object v1_10;
        com.yunke.rpa.ai.TextMatchMode v4_2;
        String v11_0;
        com.yunke.rpa.ai.TextMatchMode v17_3;
        String v11_1;
        com.yunke.repository.model.ScreenQueryRegion v18_1;
        int v5_0;
        float v14_2;
        int v0_6;
        com.yunke.rpa.ai.ScreenTextDetectionUtil$c v10_1;
        Object v7_0;
        int v5_2;
        int v0_2;
        Object v1_11;
        com.yunke.rpa.ai.ScreenTextDetectionUtil$c v10_0;
        com.yunke.repository.model.ScreenQueryRegion v2_1;
        Object v7_2;
        Object v7_3;
        Object v1_12;
        com.yunke.repository.model.ScreenQueryRegion v2_3;
        float v12_0;
        String v15_2;
        int v0_3;
        String v15_3;
        boolean v3_2;
        com.yunke.rpa.ai.TextMatchMode v4_0;
        int v0_1;
        String v8_1;
        String v8_2;
        boolean v6_0;
        com.yunke.repository.model.ScreenQueryRegion v2_2 = v3_1.o;
        com.yunke.rpa.ai.TextMatchMode v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_3 = v3_1.q;
        if (v5_3 == 0) {
            com.yunke.repository.model.ScreenQueryRegion v2_8;
            kotlin.ResultKt.throwOnFailure(v2_2);
            if (p27 == null) {
                v2_8 = "否";
            } else {
                v2_8 = "是";
            }
            int v5_6 = new StringBuilder();
            v5_6.append("准备接口获取第");
            v5_6.append(0);
            v5_6.append("次（高级版，弹窗优先：");
            v5_6.append(v2_8);
            v5_6.append("）");
            com.yunke.util.j.a(p28, v5_6.toString());
            v2_3 = p23;
            v7_3 = p27;
            v9_1 = p29;
            v10_1 = p30;
            v11_1 = p31;
            v12_0 = p32;
            v8_2 = p28;
            v15_3 = v3_1;
            v17_1 = v4_3;
            v14_2 = ((Number) this.convertImageToBase64WithScaleFactor(p23, p28).component2()).floatValue();
            v1_11 = p22;
            v3_2 = p24;
            v5_2 = p25;
            v4_2 = this;
            v0_3 = 0;
            v6_2 = p26;
            if (v0_3 >= v11_1) {
                return 0;
            } else {
                v15_3.a = v4_2;
                v15_3.b = v1_11;
                v15_3.c = v2_3;
                v15_3.d = v3_2;
                v15_3.e = v6_2;
                v15_3.f = v8_2;
                v15_3.g = v9_1;
                v15_3.h = v10_1;
                v15_3.i = v5_2;
                v15_3.j = v7_3;
                v15_3.k = v11_1;
                v15_3.m = v12_0;
                v15_3.l = v0_3;
                v15_3.n = v14_2;
                int v33 = v0_3;
                v15_3.q = 1;
                int v23_2 = v1_11;
                Object v24_2 = v2_3;
                com.yunke.repository.model.ScreenQueryRegion v25_1 = v3_2;
                int v22_2 = v4_2;
                boolean v26_1 = v5_2;
                String v28_1 = v7_3;
                IllegalStateException v29_1 = v8_2;
                com.yunke.rpa.ai.TextMatchMode v30_1 = v9_1;
                String v31_1 = v10_1;
                boolean v32_1 = v15_3;
                v2_2 = v22_2.getNewAiPositionWithTimeoutAdvanced(v23_2, v24_2, v25_1, v26_1, v6_2, v28_1, v29_1, v30_1, v31_1, v32_1);
                v1_12 = v22_2;
                v0_6 = v23_2;
                v8_1 = v24_2;
                v9_0 = v26_1;
                v4_0 = v30_1;
                v3_1 = v32_1;
                v7_0 = v17_1;
                if (v2_2 != v7_0) {
                    v11_0 = v28_1;
                    v10_0 = v11_1;
                    v18_1 = v25_1;
                    v15_2 = v31_1;
                    v17_3 = v6_2;
                    v6_0 = v29_1;
                    v5_0 = v33;
                    com.yunke.repository.model.ScreenQueryRegion v2_5 = ((com.yunke.repository.model.AiVisionResponseModel) v2_2);
                    if (v2_5 == null) {
                        Object v7_5 = v6_0;
                        v6_2 = v17_3;
                        com.yunke.rpa.ai.TextMatchMode v17_4 = v7_0;
                        com.yunke.repository.model.ScreenQueryRegion v2_7 = v18_1;
                        IllegalStateException v29_2 = v14_2;
                        float v14_3 = (v5_0 + 1);
                        int v22_3 = v12_0;
                        float v12_3 = new StringBuilder();
                        v12_3.append("新AI接口获取数据失败或超时，尝试第");
                        v12_3.append(v14_3);
                        v12_3.append("次重试");
                        com.yunke.util.j.a(v7_5, v12_3.toString());
                        if (v5_0 >= (v10_0 - 1)) {
                            v12_0 = v22_3;
                            v14_2 = v29_2;
                            v1_10 = v17_4;
                            v0_2 = v4_0;
                            v17_0 = v7_5;
                            v7_3 = v11_0;
                            v4_2 = v1_12;
                            v11_1 = v10_0;
                            v10_1 = v15_2;
                            v15_3 = v3_1;
                            v3_2 = v2_7;
                            v2_1 = v0_6;
                            v9_1 = v0_2;
                            v0_3 = (v5_0 + 1);
                            v5_2 = v9_0;
                            v17_1 = v1_10;
                            v1_11 = v2_1;
                            v2_3 = v8_1;
                            v8_2 = v17_0;
                        } else {
                            v3_1.a = v1_12;
                            v3_1.b = v0_6;
                            v3_1.c = v8_1;
                            v3_1.d = v2_7;
                            v3_1.e = v6_2;
                            v3_1.f = v7_5;
                            v3_1.g = v4_0;
                            v3_1.h = v15_2;
                            v3_1.i = v9_0;
                            v3_1.j = v11_0;
                            v3_1.k = v10_0;
                            v12_0 = v22_3;
                            v3_1.m = v12_0;
                            v3_1.l = v5_0;
                            v14_2 = v29_2;
                            v3_1.n = v14_2;
                            com.yunke.repository.model.ScreenQueryRegion v25_3 = v0_6;
                            v3_1.q = 2;
                            v1_10 = v17_4;
                            if (kotlinx.coroutines.DelayKt.delay(v12_0, v3_1) != v1_10) {
                                v0_1 = v1_12;
                                v17_0 = v7_5;
                                v7_2 = v2_7;
                                v2_1 = v25_3;
                                v4_2 = v0_1;
                                v0_2 = v4_0;
                                v15_3 = v3_1;
                                v3_2 = v7_2;
                                v7_3 = v11_0;
                                v11_1 = v10_0;
                                v10_1 = v15_2;
                            }
                        }
                    } else {
                        return v1_12.parseAiResponse(v2_5, v18_1, v0_6, v4_0, v17_3, v6_0, v14_2);
                    }
                } else {
                    v1_10 = v7_0;
                }
            }
        } else {
            if (v5_3 == 1) {
                v5_0 = v3_1.l;
                boolean v6_6 = v3_1.m;
                String v8_3 = v3_1.k;
                int v9_2 = v3_1.j;
                com.yunke.rpa.ai.ScreenTextDetectionUtil$c v10_3 = v3_1.i;
                String v11_3 = ((String) v3_1.h);
                float v12_7 = ((com.yunke.rpa.ai.TextMatchMode) v3_1.g);
                String v13_5 = ((String) v3_1.f);
                float v14_5 = ((String) v3_1.e);
                String v15_6 = ((com.yunke.repository.model.ScreenQueryRegion) v3_1.d);
                int v22_7 = v3_1.n;
                int v23_4 = ((String) v3_1.c);
                Object v24_4 = ((String) v3_1.b);
                v1_12 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v0_6 = v24_4;
                v17_3 = v14_5;
                v18_1 = v15_6;
                v14_2 = v22_7;
                v15_2 = v11_3;
                v11_0 = v9_2;
                v9_0 = v10_3;
                v10_0 = v8_3;
                v8_1 = v23_4;
                v7_0 = v4_3;
                v4_0 = v12_7;
                v6_0 = v13_5;
                v12_0 = v6_6;
            } else {
                if (v5_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v5_0 = v3_1.l;
                    String v8_0 = v3_1.m;
                    v10_0 = v3_1.k;
                    v11_0 = v3_1.j;
                    float v12_1 = v3_1.i;
                    String v13_1 = ((String) v3_1.h);
                    float v14_1 = ((com.yunke.rpa.ai.TextMatchMode) v3_1.g);
                    String v15_1 = ((String) v3_1.f);
                    v6_2 = ((String) v3_1.e);
                    v7_2 = ((com.yunke.repository.model.ScreenQueryRegion) v3_1.d);
                    int v22_1 = v3_1.n;
                    int v23_1 = ((String) v3_1.c);
                    Object v24_1 = ((String) v3_1.b);
                    Object v1_9 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    v2_1 = v24_1;
                    v0_1 = v1_9;
                    v1_10 = v4_3;
                    v4_0 = v14_1;
                    v17_0 = v15_1;
                    v14_2 = v22_1;
                    v15_2 = v13_1;
                    v8_1 = v23_1;
                    v9_0 = v12_1;
                    v12_0 = v8_0;
                }
            }
        }
        return v1_10;
    }

    static synthetic Object getNewAiPositionAdvanced$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p17, String p18, String p19, com.yunke.repository.model.ScreenQueryRegion p20, boolean p21, String p22, boolean p23, String p24, com.yunke.rpa.ai.TextMatchMode p25, String p26, int p27, long p28, kotlin.coroutines.Continuation p30, int p31, Object p32)
    {
        boolean v7;
        if ((p31 & 8) == 0) {
            v7 = p21;
        } else {
            v7 = 1;
        }
        String v8;
        if ((p31 & 16) == 0) {
            v8 = p22;
        } else {
            v8 = "";
        }
        boolean v9;
        if ((p31 & 32) == 0) {
            v9 = p23;
        } else {
            v9 = 1;
        }
        String v10;
        if ((p31 & 64) == 0) {
            v10 = p24;
        } else {
            v10 = "ai图像识别";
        }
        com.yunke.rpa.ai.TextMatchMode v11;
        if ((p31 & 128) == 0) {
            v11 = p25;
        } else {
            v11 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        String v12;
        if ((p31 & 256) == 0) {
            v12 = p26;
        } else {
            v12 = "";
        }
        int v13;
        if ((p31 & 512) == 0) {
            v13 = p27;
        } else {
            v13 = 2;
        }
        long v14;
        if ((p31 & 1024) == 0) {
            v14 = p28;
        } else {
            v14 = 2000;
        }
        return p17.getNewAiPositionAdvanced(p18, p19, p20, v7, v8, v9, v10, v11, v12, v13, v14, p30);
    }

    private final Object getNewAiPositionWithTimeoutAdvanced(String p18, String p19, com.yunke.repository.model.ScreenQueryRegion p20, boolean p21, String p22, boolean p23, String p24, com.yunke.rpa.ai.TextMatchMode p25, String p26, kotlin.coroutines.Continuation p27)
    {
        StringBuilder v1_1;
        StringBuilder v2 = p24;
        if (!(p27 instanceof com.yunke.rpa.ai.ScreenTextDetectionUtil$d)) {
            v1_1 = new com.yunke.rpa.ai.ScreenTextDetectionUtil$d(this, p27);
        } else {
            v1_1 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$d) p27);
            String v3_4 = ((com.yunke.rpa.ai.ScreenTextDetectionUtil$d) p27).d;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.ai.ScreenTextDetectionUtil$d) p27).d = (v3_4 - -2147483648);
            }
        }
        StringBuilder v1_8;
        com.yunke.rpa.ai.ScreenTextDetectionUtil$d v12 = v1_1;
        int v0_1 = v12.b;
        Object v13 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v1_3 = v12.d;
        try {
            if (v1_3 == null) {
                int v0_2;
                kotlin.ResultKt.throwOnFailure(v0_1);
                if (!p23) {
                    v0_2 = "否";
                } else {
                    v0_2 = "是";
                }
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("新AI接口请求图片路径：");
                v1_5.append(p19);
                v1_5.append("，弹窗优先：");
                v1_5.append(v0_2);
                com.yunke.util.j.a(p24, v1_5.toString());
                try {
                    int v0_7 = new com.yunke.rpa.ai.ScreenTextDetectionUtil$e(p19, p24, p18, p20, p21, p22, p23, p25, p26, 0);
                    v12.a = p24;
                    v12.d = 1;
                    v0_1 = kotlinx.coroutines.TimeoutKt.withTimeout(java.util.concurrent.TimeUnit.SECONDS.toMillis(30), v0_7, v12);
                } catch (int v0_8) {
                    int v0_12 = v0_8.getMessage();
                    StringBuilder v1_12 = new StringBuilder();
                    v1_12.append("新AI接口请求异常：");
                    v1_12.append(v0_12);
                    com.yunke.util.j.a(v2, v1_12.toString());
                }
                if (v0_1 != v13) {
                    v1_8 = p24;
                    return ((com.yunke.repository.model.AiVisionResponseModel) v0_1);
                } else {
                    return v13;
                }
            } else {
                if (v1_3 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_8 = ((String) v12.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    return ((com.yunke.repository.model.AiVisionResponseModel) v0_1);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            v2 = v1_8;
            com.yunke.util.j.a(v2, "新AI接口请求超时（30秒内未返回）");
        } catch (int v0_8) {
            v2 = v1_8;
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
        }
        return 0;
    }

    static synthetic Object getNewAiPositionWithTimeoutAdvanced$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p2, String p3, String p4, com.yunke.repository.model.ScreenQueryRegion p5, boolean p6, String p7, boolean p8, String p9, com.yunke.rpa.ai.TextMatchMode p10, String p11, kotlin.coroutines.Continuation p12, int p13, Object p14)
    {
        if ((p13 & 8) != 0) {
            p6 = 1;
        }
        if ((p13 & 16) != 0) {
            p7 = "";
        }
        if ((p13 & 32) != 0) {
            p8 = 1;
        }
        if ((p13 & 64) != 0) {
            p9 = "ai图像识别";
        }
        if ((p13 & 128) != 0) {
            p10 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        if ((p13 & 256) != 0) {
            p11 = "";
        }
        return p2.getNewAiPositionWithTimeoutAdvanced(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    private final boolean isNotFoundResponse(String p8)
    {
        boolean v2 = "未找到";
        String v4 = "cannot find";
        java.util.Iterator v0_0 = kotlin.collections.CollectionsKt.listOf(new String[] {"未找到指定文字", "找不到"}));
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.text.StringsKt.contains(p8, ((String) v0_1.next()), 1)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean isTextMatching(String p5, String p6, com.yunke.rpa.ai.TextMatchMode p7, String p8)
    {
        boolean v2_0;
        String v0_3 = com.yunke.rpa.ai.ScreenTextDetectionUtil$WhenMappings.a[p7.ordinal()];
        if (v0_3 == 1) {
            v2_0 = kotlin.text.StringsKt.equals(p5, p6, 0);
        } else {
            if (v0_3 == 2) {
                v2_0 = kotlin.text.StringsKt.contains(p5, p6, 0);
            } else {
                if (v0_3 == 3) {
                    v2_0 = kotlin.text.StringsKt.startsWith(p5, p6, 0);
                } else {
                    if (v0_3 == 4) {
                        v2_0 = kotlin.text.StringsKt.endsWith(p5, p6, 0);
                    } else {
                        if (v0_3 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            try {
                                v2_0 = new kotlin.text.Regex(p6).matches(p5);
                            } catch (String v0_4) {
                                String v0_5 = v0_4.getMessage();
                                StringBuilder v1_5 = new StringBuilder();
                                v1_5.append("正则表达式匹配异常：");
                                v1_5.append(v0_5);
                                com.yunke.util.j.a(p8, v1_5.toString());
                            }
                        }
                    }
                }
            }
        }
        String v0_8 = new StringBuilder();
        v0_8.append("文本匹配检查 - 标签：\"");
        v0_8.append(p5);
        v0_8.append("\"，目标：\"");
        v0_8.append(p6);
        v0_8.append("\"，模式：");
        v0_8.append(p7);
        v0_8.append("，结果：");
        v0_8.append(v2_0);
        com.yunke.util.j.a(p8, v0_8.toString());
        return v2_0;
    }

    private final boolean isValidCoordinates(java.util.List p12, String p13)
    {
        if (p12.size() == 4) {
            String v0_6 = ((Number) p12.get(0)).floatValue();
            float v3_2 = ((Number) p12.get(1)).floatValue();
            float v4_3 = ((Number) p12.get(2)).floatValue();
            String v12_8 = ((Number) p12.get(3)).floatValue();
            if ((v0_6 >= 0) && ((v3_2 >= 0) && ((v4_3 >= 0) && (v12_8 >= 0)))) {
                if ((v4_3 > v0_6) && (v12_8 > v3_2)) {
                    if ((v0_6 <= 1167867904) && ((v3_2 <= 1167867904) && ((v4_3 <= 1167867904) && (v12_8 <= 1167867904)))) {
                        float v5_9 = (v4_3 - v0_6);
                        float v6_6 = (v12_8 - v3_2);
                        if ((v5_9 >= 1065353216) && (v6_6 >= 1065353216)) {
                            StringBuilder v2_2 = new StringBuilder();
                            v2_2.append("坐标验证通过：[");
                            v2_2.append(v0_6);
                            v2_2.append(", ");
                            v2_2.append(v3_2);
                            v2_2.append(", ");
                            v2_2.append(v4_3);
                            v2_2.append(", ");
                            v2_2.append(v12_8);
                            v2_2.append("]，宽度=");
                            v2_2.append(v5_9);
                            v2_2.append(", 高度=");
                            v2_2.append(v6_6);
                            com.yunke.util.j.a(p13, v2_2.toString());
                            return 1;
                        } else {
                            String v12_12 = new StringBuilder();
                            v12_12.append("矩形区域过小：宽度=");
                            v12_12.append(v5_9);
                            v12_12.append(", 高度=");
                            v12_12.append(v6_6);
                            com.yunke.util.j.a(p13, v12_12.toString());
                            return 0;
                        }
                    } else {
                        StringBuilder v1_8 = new StringBuilder();
                        v1_8.append("坐标值过大：[");
                        v1_8.append(v0_6);
                        v1_8.append(", ");
                        v1_8.append(v3_2);
                        v1_8.append(", ");
                        v1_8.append(v4_3);
                        v1_8.append(", ");
                        v1_8.append(v12_8);
                        v1_8.append("]");
                        com.yunke.util.j.a(p13, v1_8.toString());
                        return 0;
                    }
                } else {
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("坐标顺序不正确：[");
                    v1_2.append(v0_6);
                    v1_2.append(", ");
                    v1_2.append(v3_2);
                    v1_2.append(", ");
                    v1_2.append(v4_3);
                    v1_2.append(", ");
                    v1_2.append(v12_8);
                    v1_2.append("]");
                    com.yunke.util.j.a(p13, v1_2.toString());
                    return 0;
                }
            } else {
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("坐标包含负数：[");
                v1_4.append(v0_6);
                v1_4.append(", ");
                v1_4.append(v3_2);
                v1_4.append(", ");
                v1_4.append(v4_3);
                v1_4.append(", ");
                v1_4.append(v12_8);
                v1_4.append("]");
                com.yunke.util.j.a(p13, v1_4.toString());
                return 0;
            }
        } else {
            String v12_4 = p12.size();
            String v0_2 = new StringBuilder();
            v0_2.append("坐标数组长度不正确：");
            v0_2.append(v12_4);
            com.yunke.util.j.a(p13, v0_2.toString());
            return 0;
        }
    }

    static synthetic boolean isValidCoordinates$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.isValidCoordinates(p1, p2);
    }

    private final java.util.List parseAiResponse(com.yunke.repository.model.AiVisionResponseModel p20, com.yunke.repository.model.ScreenQueryRegion p21, String p22, com.yunke.rpa.ai.TextMatchMode p23, String p24, String p25, float p26)
    {
        com.yunke.rpa.ai.TextMatchMode v3_2 = p26;
        String v4_8 = "，类型：";
        int v8_5 = 0;
        String v0_56 = p21.getDescription();
        String v9_1 = new StringBuilder();
        v9_1.append("开始解析AI响应，查询区域：");
        v9_1.append(v0_56);
        com.yunke.util.j.a(p25, v9_1.toString());
        if (!p20.getChoices().isEmpty()) {
            String v9_12 = 0;
            String v0_23 = ((com.yunke.repository.model.AiVisionChoiceModel) p20.getChoices().get(0));
            if (v0_23.getMessage() != null) {
                java.util.ArrayList v10_5 = v0_23.getMessage().getContent();
                if ((v10_5 != null) && (!kotlin.text.StringsKt.isBlank(v10_5))) {
                    if (!this.isNotFoundResponse(v10_5)) {
                        if ((kotlin.text.StringsKt.startsWith$default(kotlin.text.StringsKt.trim(v10_5).toString(), "[", 0, 2, 0)) && (kotlin.text.StringsKt.endsWith$default(kotlin.text.StringsKt.trim(v10_5).toString(), "]", 0, 2, 0))) {
                            try {
                                String v0_50 = new org.json.JSONArray(kotlin.text.StringsKt.trim(v10_5).toString());
                            } catch (String v0_52) {
                                String v0_53 = v0_52.getMessage();
                                java.util.List v12_12 = new StringBuilder();
                                v12_12.append("数组格式检查失败，继续常规JSON解析：");
                                v12_12.append(v0_53);
                                com.yunke.util.j.a(p25, v12_12.toString());
                            }
                            if (v0_50.length() == 1) {
                                String v0_51 = v0_50.getString(0);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_51, "firstElement");
                                if (this.isNotFoundResponse(v0_51)) {
                                    java.util.List v12_4 = new StringBuilder();
                                    v12_4.append("AI以数组格式表示未找到指定文字：");
                                    v12_4.append(v0_51);
                                    com.yunke.util.j.a(p25, v12_4.toString());
                                    return 0;
                                }
                            }
                        }
                        String v0_55 = this.extractJsonFromResponse(v10_5, p25);
                        if (v0_55 != null) {
                            int v16_0;
                            String v0_57 = this.parseAllCoordinatesAndTypeFromJson(v0_55, p25);
                            if ((v0_57 != null) && (!v0_57.isEmpty())) {
                                java.util.ArrayList v10_7 = v0_57.size();
                                java.util.List v12_0 = new StringBuilder();
                                v12_0.append("解析得到");
                                v12_0.append(v10_7);
                                v12_0.append("个元素");
                                com.yunke.util.j.a(p25, v12_0.toString());
                                java.util.ArrayList v10_2 = new java.util.ArrayList();
                                java.util.List v12_2 = new java.util.ArrayList();
                                String v0_0 = v0_57.iterator();
                                while (v0_0.hasNext()) {
                                    String v13_2 = v0_0.next();
                                    int v14 = (v9_12 + 1);
                                    if (v9_12 < null) {
                                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                                    }
                                    String v13_3 = ((kotlin.Triple) v13_2);
                                    String v9_3 = ((java.util.List) v13_3.component1());
                                    String v15_1 = ((String) v13_3.component2());
                                    String v13_5 = ((String) v13_3.component3());
                                    v16_0 = v8_5;
                                    com.yunke.repository.model.TextNetItemModel v18;
                                    int v8_1 = new StringBuilder();
                                    v8_1.append("处理第");
                                    v8_1.append(v14);
                                    v8_1.append("个元素 - 原始坐标（基于缩小图片）：");
                                    v8_1.append(v9_3);
                                    v8_1.append(v4_8);
                                    v8_1.append(v15_1);
                                    v8_1.append("，标签：");
                                    v8_1.append(v13_5);
                                    com.yunke.util.j.a(p25, v8_1.toString());
                                    int v8_3 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE;
                                    String v9_4 = v8_3.fixCoordinatesOrder(v9_3, p25);
                                    StringBuilder v11_4 = new StringBuilder();
                                    v11_4.append("第");
                                    v11_4.append(v14);
                                    boolean v17 = v0_0;
                                    v11_4.append("个元素修正后坐标：");
                                    v11_4.append(v9_4);
                                    com.yunke.util.j.a(p25, v11_4.toString());
                                    String v0_18 = v8_3.scaleCoordinatesToOriginalSize(v9_4, v3_2);
                                    String v9_6 = new StringBuilder();
                                    v9_6.append("第");
                                    v9_6.append(v14);
                                    v9_6.append("个元素缩放到原始尺寸的坐标：");
                                    v9_6.append(v0_18);
                                    v9_6.append("（缩放因子：");
                                    v9_6.append(v3_2);
                                    v9_6.append("）");
                                    com.yunke.util.j.a(p25, v9_6.toString());
                                    if (!v8_3.isValidCoordinates(v0_18, p25)) {
                                        com.yunke.rpa.ai.TextMatchMode v3 = p23;
                                        v18 = v4_8;
                                        String v4_1 = new StringBuilder();
                                        v4_1.append("第");
                                        v4_1.append(v14);
                                        v4_1.append("个元素坐标无效：");
                                        v4_1.append(v0_18);
                                        v4_1.append("，跳过");
                                        com.yunke.util.j.a(p25, v4_1.toString());
                                    } else {
                                        com.yunke.rpa.ai.TextMatchMode v3_4;
                                        String v9_11 = new StringBuilder();
                                        v9_11.append("第");
                                        v9_11.append(v14);
                                        v9_11.append("个元素坐标有效：");
                                        v9_11.append(v0_18);
                                        v9_11.append(v4_8);
                                        v9_11.append(v15_1);
                                        com.yunke.util.j.a(p25, v9_11.toString());
                                        String v9_14 = v15_1.hashCode();
                                        if (v9_14 == -1662836996) {
                                            v18 = v4_8;
                                            if (v15_1.equals("element")) {
                                                String v4_4 = p21.getDescription();
                                                String v9_16 = new StringBuilder();
                                                v9_16.append("图片元素：");
                                                v9_16.append(v13_5);
                                                v9_16.append("（");
                                                v9_16.append(v4_4);
                                                v9_16.append("）");
                                                v3_4 = v9_16.toString();
                                            } else {
                                                String v4_10 = p21.getDescription();
                                                String v9_22 = new StringBuilder();
                                                v9_22.append("AI识别：");
                                                v9_22.append(v13_5);
                                                v9_22.append("（");
                                                v9_22.append(v4_10);
                                                v9_22.append("）");
                                                v3_4 = v9_22.toString();
                                            }
                                        } else {
                                            if (v9_14 == 3556653) {
                                                v18 = v4_8;
                                                if (v15_1.equals("text")) {
                                                    String v4_7 = p21.getDescription();
                                                    String v9_18 = new StringBuilder();
                                                    v9_18.append("文字识别：");
                                                    v9_18.append(v13_5);
                                                    v9_18.append("（");
                                                    v9_18.append(v4_7);
                                                    v9_18.append("）");
                                                    v3_4 = v9_18.toString();
                                                } else {
                                                }
                                            } else {
                                                if (v9_14 == 876380325) {
                                                    if (v15_1.equals("popup_close")) {
                                                        String v9_20 = p21.getDescription();
                                                        StringBuilder v11_14 = new StringBuilder();
                                                        v18 = v4_8;
                                                        v11_14.append("AI智能弹窗关闭：");
                                                        v11_14.append(v13_5);
                                                        v11_14.append("（");
                                                        v11_14.append(v9_20);
                                                        v11_14.append("）");
                                                        v3_4 = v11_14.toString();
                                                        String v4_12 = new com.yunke.repository.model.TextNetItemModel(v15_1, v3_4, 1, kotlin.collections.CollectionsKt.toMutableList(v0_18));
                                                        v10_2.add(v4_12);
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v15_1, "popup_close")) {
                                                            v3 = p23;
                                                        } else {
                                                            if (!v8_3.isTextMatching(v13_5, p22, p23, p25)) {
                                                                v3_2 = p26;
                                                                v9_12 = v14;
                                                                v8_5 = v16_0;
                                                                v0_0 = v17;
                                                                v4_8 = v18;
                                                            } else {
                                                            }
                                                        }
                                                        v12_2.add(v4_12);
                                                        String v0_29 = new StringBuilder();
                                                        v0_29.append("第");
                                                        v0_29.append(v14);
                                                        v0_29.append("个元素匹配目标文字：");
                                                        v0_29.append(v13_5);
                                                        com.yunke.util.j.a(p25, v0_29.toString());
                                                    } else {
                                                    }
                                                }
                                                v18 = v4_8;
                                            }
                                        }
                                    }
                                }
                                v16_0 = v8_5;
                                if (!v10_2.isEmpty()) {
                                    if (v12_2.isEmpty()) {
                                        if (p24.length() <= 0) {
                                            com.yunke.util.j.a(p25, "文本查询模式：未找到精确匹配目标文字的元素，AI识别了其他内容，但不符合要求，返回null");
                                            return v16_0;
                                        } else {
                                            com.yunke.util.j.a(p25, "图片查询模式：未找到精确匹配，但考虑到图片描述可能不够精确，返回第一个找到的元素作为备选");
                                            v12_2 = kotlin.collections.CollectionsKt.listOf(kotlin.collections.CollectionsKt.first(v10_2));
                                        }
                                    } else {
                                        String v0_7 = v12_2.size();
                                        String v1_2 = new StringBuilder();
                                        v1_2.append("找到");
                                        v1_2.append(v0_7);
                                        v1_2.append("个匹配目标文字的元素，返回匹配结果");
                                        com.yunke.util.j.a(p25, v1_2.toString());
                                    }
                                    String v0_10 = v12_2.size();
                                    String v1_4 = new StringBuilder();
                                    v1_4.append("最终返回");
                                    v1_4.append(v0_10);
                                    v1_4.append("个元素");
                                    com.yunke.util.j.a(p25, v1_4.toString());
                                    return v12_2;
                                } else {
                                    com.yunke.util.j.a(p25, "所有元素的坐标都无效");
                                    return v16_0;
                                }
                            } else {
                                v16_0 = 0;
                                com.yunke.util.j.a(p25, "无法从JSON中解析坐标数据");
                                return 0;
                            }
                        } else {
                            com.yunke.util.j.a(p25, "无法从响应中提取有效的坐标信息");
                            return 0;
                        }
                    } else {
                        com.yunke.util.j.a(p25, "AI明确表示未找到指定文字");
                        return 0;
                    }
                } else {
                    com.yunke.util.j.a(p25, "AI响应内容为空，无法解析");
                    return 0;
                }
            } else {
                com.yunke.util.j.a(p25, "AI响应message为空，无法解析");
                return 0;
            }
        } else {
            com.yunke.util.j.a(p25, "AI响应choices为空，无法解析");
            return 0;
        }
    }

    static synthetic java.util.List parseAiResponse$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p8, com.yunke.repository.model.AiVisionResponseModel p9, com.yunke.repository.model.ScreenQueryRegion p10, String p11, com.yunke.rpa.ai.TextMatchMode p12, String p13, String p14, float p15, int p16, Object p17)
    {
        if ((p16 & 16) != 0) {
            p13 = "";
        }
        if ((p16 & 32) != 0) {
            p14 = "ai图像识别";
        }
        float v7;
        if ((p16 & 64) == 0) {
            v7 = p15;
        } else {
            v7 = 1077936128;
        }
        return p8.parseAiResponse(p9, p10, p11, p12, p13, p14, v7);
    }

    private final java.util.List parseAllCoordinatesAndTypeFromJson(String p13, String p14)
    {
        String v2_5 = new StringBuilder();
        v2_5.append("开始解析JSON坐标和类型信息（多元素），内容：");
        v2_5.append(p13);
        com.yunke.util.j.a(p14, v2_5.toString());
        String v2_1 = new java.util.ArrayList();
        String v3_3 = new org.json.JSONArray(p13);
        int v4_1 = v3_3.length();
        int v5_1 = new StringBuilder();
        v5_1.append("成功解析为JSON数组，长度：");
        v5_1.append(v4_1);
        com.yunke.util.j.a(p14, v5_1.toString());
        if (v3_3.length() != 0) {
            int v4_4 = v3_3.length();
            int v5_2 = 0;
            String v6_0 = 0;
            while (v6_0 < v4_4) {
                try {
                    String v7_7 = v3_3.get(v6_0);
                    StringBuilder v8_9 = (v6_0 + 1);
                    String v9_4 = v7_7.getClass().getSimpleName();
                    String v10_2 = new StringBuilder();
                    v10_2.append("数组第");
                    v10_2.append(v8_9);
                    v10_2.append("个元素类型：");
                    v10_2.append(v9_4);
                    v10_2.append("，内容：");
                    v10_2.append(v7_7);
                    com.yunke.util.j.a(p14, v10_2.toString());
                } catch (String v7_9) {
                    StringBuilder v8_0 = (v6_0 + 1);
                    String v7_0 = v7_9.getMessage();
                    String v9_1 = new StringBuilder();
                    v9_1.append("获取数组第");
                    v9_1.append(v8_0);
                    v9_1.append("个元素失败：");
                    v9_1.append(v7_0);
                    com.yunke.util.j.a(p14, v9_1.toString());
                }
                v6_0++;
            }
            int v4_5 = v3_3.length();
            while (v5_2 < v4_5) {
                String v6_2 = v3_3.getJSONObject(v5_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "jsonObject");
                String v6_3 = this.parseJsonObjectToCoordinate(v6_2, (v5_2 + 1), p14);
            }
            if (!v2_1.isEmpty()) {
                String v13_8 = v2_1.size();
                StringBuilder v0_13 = new StringBuilder();
                v0_13.append("成功解析");
                v0_13.append(v13_8);
                v0_13.append("个元素的坐标数据");
                com.yunke.util.j.a(p14, v0_13.toString());
                return v2_1;
            } else {
                com.yunke.util.j.a(p14, "未解析到任何有效的坐标数据");
                return 0;
            }
        } else {
            com.yunke.util.j.a(p14, "JSON数组为空，无坐标数据");
            return 0;
        }
    }

    static synthetic java.util.List parseAllCoordinatesAndTypeFromJson$default(com.yunke.rpa.ai.ScreenTextDetectionUtil p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "ai图像识别";
        }
        return p0.parseAllCoordinatesAndTypeFromJson(p1, p2);
    }

    private final kotlin.Triple parseJsonObjectToCoordinate(org.json.JSONObject p11, int p12, String p13)
    {
        String v5_13 = new StringBuilder();
        v5_13.append("解析第");
        v5_13.append(p12);
        v5_13.append("个JSON对象：");
        v5_13.append(p11);
        com.yunke.util.j.a(p13, v5_13.toString());
        if (!p11.has("bbox_2d")) {
            String v11_5 = new StringBuilder();
            v11_5.append("第");
            v11_5.append(p12);
            v11_5.append("个JSON对象中未找到bbox_2d字段，跳过");
            com.yunke.util.j.a(p13, v11_5.toString());
        } else {
            String v1_4;
            kotlin.Triple v2_14 = p11.getJSONArray("bbox_2d");
            String v5_7 = v2_14.length();
            int v7_6 = new StringBuilder();
            v7_6.append("找到第");
            v7_6.append(p12);
            v7_6.append("个元素的bbox_2d字段，数组长度：");
            v7_6.append(v5_7);
            com.yunke.util.j.a(p13, v7_6.toString());
            if (!p11.has("type")) {
                String v1_2 = new StringBuilder();
                v1_2.append("第");
                v1_2.append(p12);
                v1_2.append("个元素缺少type字段，使用默认值text");
                com.yunke.util.j.a(p13, v1_2.toString());
                v1_4 = "text";
            } else {
                v1_4 = p11.getString("type");
            }
            String v11_7;
            if (!p11.has("label")) {
                v11_7 = "AI识别结果";
            } else {
                v11_7 = p11.getString("label");
            }
            StringBuilder v0_12 = new StringBuilder();
            v0_12.append("第");
            v0_12.append(p12);
            v0_12.append("个元素 - 类型：");
            v0_12.append(v1_4);
            v0_12.append("，标签：");
            v0_12.append(v11_7);
            com.yunke.util.j.a(p13, v0_12.toString());
            int v7_4 = 0;
            if (v2_14.length() != 4) {
                if (v2_14.length() != 2) {
                    String v11_8 = v2_14.length();
                    StringBuilder v0_17 = new StringBuilder();
                    v0_17.append("第");
                    v0_17.append(p12);
                    v0_17.append("个元素bbox_2d数组长度不支持：");
                    v0_17.append(v11_8);
                    v0_17.append("，跳过");
                    com.yunke.util.j.a(p13, v0_17.toString());
                } else {
                    StringBuilder v0_1 = ((float) v2_14.getDouble(0));
                    kotlin.Triple v2_0 = ((float) v2_14.getDouble(1));
                    StringBuilder v0_5 = kotlin.collections.CollectionsKt.listOf(new Float[] {Float.valueOf((v0_1 - 1084227584)), Float.valueOf((v2_0 - 1084227584)), Float.valueOf((v0_1 + 1084227584)), Float.valueOf((v2_0 + 1084227584))}));
                    kotlin.Triple v2_4 = new StringBuilder();
                    v2_4.append("第");
                    v2_4.append(p12);
                    v2_4.append("个元素从2个坐标值扩展为矩形：");
                    v2_4.append(v0_5);
                    com.yunke.util.j.a(p13, v2_4.toString());
                    return new kotlin.Triple(v0_5, v1_4, v11_7);
                }
            } else {
                StringBuilder v0_7 = new java.util.ArrayList();
                String v5_4 = v2_14.length();
                while (v7_4 < v5_4) {
                    v0_7.add(Float.valueOf(((float) v2_14.getDouble(v7_4))));
                    v7_4++;
                }
                kotlin.Triple v2_9 = new StringBuilder();
                v2_9.append("第");
                v2_9.append(p12);
                v2_9.append("个元素成功解析bbox_2d坐标：");
                v2_9.append(v0_7);
                com.yunke.util.j.a(p13, v2_9.toString());
                return new kotlin.Triple(v0_7, v1_4, v11_7);
            }
        }
        return 0;
    }

    private final java.util.List parseStringifiedJsonArray(String p12, String p13)
    {
        com.yunke.util.j.a(p13, "尝试解析字符串化JSON数组格式");
        StringBuilder v0_22 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"([^\"]+)\"\\s*\\]"), p12, 0, 2, 0);
        if (v0_22 != null) {
            StringBuilder v0_3 = kotlin.text.StringsKt.replace$default(((String) v0_22.getGroupValues().get(1)), "\\\"", "\"", 0, 4, 0);
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append("从字符串化数组中提取JSON：");
            v5_3.append(v0_3);
            com.yunke.util.j.a(p13, v5_3.toString());
            try {
                StringBuilder v0_5 = this.parseJsonObjectToCoordinate(new org.json.JSONObject(v0_3), 1, p13);
            } catch (StringBuilder v0_6) {
                StringBuilder v0_7 = v0_6.getMessage();
                StringBuilder v5_8 = new StringBuilder();
                v5_8.append("解析提取的JSON字符串失败：");
                v5_8.append(v0_7);
                com.yunke.util.j.a(p13, v5_8.toString());
            }
            if (v0_5 != null) {
                return kotlin.collections.CollectionsKt.listOf(v0_5);
            }
        }
        String v12_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"\\{([^}]+)\\}\"\\s*\\]"), p12, 0, 2, 0);
        if (v12_5 != null) {
            String v12_8 = ((String) v12_5.getGroupValues().get(1));
            StringBuilder v0_13 = new StringBuilder();
            v0_13.append("{");
            v0_13.append(v12_8);
            v0_13.append("}");
            String v12_10 = v0_13.toString();
            StringBuilder v0_15 = new StringBuilder();
            v0_15.append("从转义字符串数组中重构JSON：");
            v0_15.append(v12_10);
            com.yunke.util.j.a(p13, v0_15.toString());
            try {
                String v12_11 = this.parseJsonObjectToCoordinate(new org.json.JSONObject(v12_10), 1, p13);
            } catch (StringBuilder v0_19) {
                String v12_13 = v0_19.getMessage();
                StringBuilder v0_21 = new StringBuilder();
                v0_21.append("解析重构的JSON字符串失败：");
                v0_21.append(v12_13);
                com.yunke.util.j.a(p13, v0_21.toString());
            }
            if (v12_11 != null) {
                return kotlin.collections.CollectionsKt.listOf(v12_11);
            }
        }
        com.yunke.util.j.a(p13, "字符串化JSON数组格式解析失败");
        return 0;
    }

    private final java.util.List scaleCoordinatesToOriginalSize(java.util.List p3, float p4)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p3, 10));
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            v0_1.add(Float.valueOf((((Number) v3_1.next()).floatValue() * p4)));
        }
        return v0_1;
    }

    private final Object showOrHide(boolean p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.rpa.ai.ScreenTextDetectionUtil$f(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final Object findTextInBottomHalf(String p13, android.content.Context p14, boolean p15, String p16, boolean p17, String p18, com.yunke.rpa.ai.TextMatchMode p19, String p20, kotlin.coroutines.Continuation p21)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, p15, p16, p17, p18, p19, p20, p21);
    }

    public final Object findTextInLeftHalf(String p13, android.content.Context p14, boolean p15, String p16, boolean p17, String p18, com.yunke.rpa.ai.TextMatchMode p19, String p20, kotlin.coroutines.Continuation p21)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, com.yunke.repository.model.ScreenQueryRegion.LEFT_HALF, p15, p16, p17, p18, p19, p20, p21);
    }

    public final Object findTextInRegion(String p13, android.content.Context p14, com.yunke.repository.model.ScreenQueryRegion p15, boolean p16, String p17, boolean p18, String p19, com.yunke.rpa.ai.TextMatchMode p20, String p21, kotlin.coroutines.Continuation p22)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, p15, p16, p17, p18, p19, p20, p21, p22);
    }

    public final Object findTextInRightHalf(String p13, android.content.Context p14, boolean p15, String p16, boolean p17, String p18, com.yunke.rpa.ai.TextMatchMode p19, String p20, kotlin.coroutines.Continuation p21)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, com.yunke.repository.model.ScreenQueryRegion.RIGHT_HALF, p15, p16, p17, p18, p19, p20, p21);
    }

    public final Object findTextInTopHalf(String p13, android.content.Context p14, boolean p15, String p16, boolean p17, String p18, com.yunke.rpa.ai.TextMatchMode p19, String p20, kotlin.coroutines.Continuation p21)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, com.yunke.repository.model.ScreenQueryRegion.TOP_HALF, p15, p16, p17, p18, p19, p20, p21);
    }

    public final Object findTextOnScreen(String p13, android.content.Context p14, boolean p15, String p16, boolean p17, String p18, com.yunke.rpa.ai.TextMatchMode p19, String p20, kotlin.coroutines.Continuation p21)
    {
        return this.getBitMapWithNewApiAdvanced("", p13, p14, com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN, p15, p16, p17, p18, p19, p20, p21);
    }

    public final void windowTaskExecuteCancelVisibility(boolean p2)
    {
        int v2_1;
        com.hjq.window.n vtmp1 = com.hjq.window.n.w("script_task_cancel");
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        vtmp1.W0(v2_1);
        return;
    }

    public final void windowTaskExecuteLogVisibility(boolean p2)
    {
        int v2_1;
        com.hjq.window.n vtmp1 = com.hjq.window.n.w("task_execute_log");
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        vtmp1.W0(v2_1);
        return;
    }
}
