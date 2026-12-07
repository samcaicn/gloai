package com.yunke.rpa.business.scripts.aiimg;
public final class d {
    public static final com.yunke.rpa.business.scripts.aiimg.d a;
    public static final kotlin.c b;

    static d()
    {
        com.yunke.rpa.business.scripts.aiimg.d.a = new com.yunke.rpa.business.scripts.aiimg.d();
        com.yunke.rpa.business.scripts.aiimg.d.b = kotlin.d.a(com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$aiRepository$2.INSTANCE);
        return;
    }

    public d()
    {
        return;
    }

    public static float a(int p6, String p7, int p8)
    {
        if (((float) p8) > 1148846080) {
            float v1_1 = (((float) p8) / 1148846080);
            int v2_3 = ((int) (((float) p6) / v1_1));
            int v0_1 = ((int) (((float) p8) / v1_1));
            timber.log.Timber$b v7_1 = timber.log.Timber.a.v(p7);
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("原始图片尺寸");
            v4_2.append(p6);
            v4_2.append("x");
            v4_2.append(p8);
            v4_2.append("，基于高度限制计算缩放因子：");
            v4_2.append(v1_1);
            v4_2.append("，缩放后尺寸：");
            v4_2.append(v2_3);
            v4_2.append("x");
            v4_2.append(v0_1);
            Object[] v8_3 = new Object[0];
            v7_1.a(v4_2.toString(), v8_3);
            return v1_1;
        } else {
            String v6_4 = timber.log.Timber.a.v(p7);
            timber.log.Timber$b v7_3 = new StringBuilder();
            v7_3.append("原始图片高度");
            v7_3.append(p8);
            v7_3.append("已经满足要求，不需要缩放");
            Object[] v8_5 = new Object[0];
            v6_4.a(v7_3.toString(), v8_5);
            return 1065353216;
        }
    }

    public static String e(String p2, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p3)
    {
        StringBuilder v3_4 = com.yunke.rpa.business.scripts.aiimg.c.a[p3.ordinal()];
        if (v3_4 == 1) {
            StringBuilder v3_12 = new StringBuilder();
            v3_12.append("精确显示\'");
            v3_12.append(p2);
            v3_12.append("\'文字的元素，必须完全匹配");
            return v3_12.toString();
        } else {
            if (v3_4 == 2) {
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("包含\'");
                v3_2.append(p2);
                v3_2.append("\'文字的元素");
                return v3_2.toString();
            } else {
                if (v3_4 == 3) {
                    StringBuilder v3_6 = new StringBuilder();
                    v3_6.append("以\'");
                    v3_6.append(p2);
                    v3_6.append("\'开头的元素");
                    return v3_6.toString();
                } else {
                    if (v3_4 == 4) {
                        StringBuilder v3_8 = new StringBuilder();
                        v3_8.append("以\'");
                        v3_8.append(p2);
                        v3_8.append("\'结尾的元素");
                        return v3_8.toString();
                    } else {
                        if (v3_4 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            StringBuilder v3_10 = new StringBuilder();
                            v3_10.append("匹配\'");
                            v3_10.append(p2);
                            v3_10.append("\'正则的元素");
                            return v3_10.toString();
                        }
                    }
                }
            }
        }
    }

    public static String f(String p1, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p2, String p3, boolean p4, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p5, String p6)
    {
        if (p4 == null) {
            String v2_2 = p2.getPromptText();
            String v3_1 = com.yunke.rpa.business.scripts.aiimg.d.e(p6, p5);
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append(p1);
            v4_4.append("：");
            v4_4.append(v2_2);
            v4_4.append(v3_1);
            return v4_4.toString();
        } else {
            String v2_1 = p2.getPromptText();
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append(p1);
            v4_2.append("：");
            v4_2.append(v2_1);
            v4_2.append("符合\'");
            v4_2.append(p3);
            v4_2.append("\'描述的元素（图标、文字或按钮）");
            return v4_2.toString();
        }
    }

    public static String g(String p9, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p10, boolean p11, String p12, boolean p13, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p14, String p15)
    {
        String v3_1;
        if (p12.length() <= 0) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        if (v3_1 == null) {
            p12 = com.yunke.rpa.business.scripts.aiimg.d.q(p9, p14);
        }
        Object[] v13_1;
        String v9_1 = com.yunke.rpa.business.scripts.aiimg.d.i(p12, v3_1, p10, p11, p13, p14, p9);
        timber.log.Timber$b v10_1 = timber.log.Timber.a;
        String v11_1 = v10_1.v(p15);
        if (v3_1 == null) {
            v13_1 = "文字搜索";
        } else {
            v13_1 = "图片元素搜索";
        }
        String v14_1;
        if (p11 == null) {
            v14_1 = "关闭";
        } else {
            v14_1 = "开启";
        }
        String v0_1;
        if (p13 == null) {
            v0_1 = "否";
        } else {
            v0_1 = "是";
        }
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("构建查询提示语，搜索类型：");
        v2_2.append(v13_1);
        v2_2.append("，原始文字：");
        v2_2.append(p9);
        v2_2.append("，文本匹配模式：");
        v2_2.append(p14);
        v2_2.append("，目标描述：");
        v2_2.append(p12);
        v2_2.append("，弹窗检测：");
        v2_2.append(v14_1);
        v2_2.append("，弹窗优先：");
        v2_2.append(v0_1);
        Object[] v13_5 = new Object[0];
        v11_1.a(v2_2.toString(), v13_5);
        timber.log.Timber$b v10_2 = v10_1.v(p15);
        String v11_3 = new StringBuilder();
        v11_3.append("完整提示语：");
        v11_3.append(v9_1);
        Object[] v12_6 = new Object[0];
        v10_2.a(v11_3.toString(), v12_6);
        return v9_1;
    }

    public static String h(String p13, String p14)
    {
        timber.log.Timber$b v2_2 = timber.log.Timber.a;
        float v5_4 = new Object[0];
        v2_2.v(p14).a("尝试从描述性文字中提取坐标", v5_4);
        String v3_4 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*\\]"), p13, 0, 2, 0);
        if (v3_4 == null) {
            String v3_23 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\{\\s*[\'\"]?bbox_2d[\'\"]?\\s*:\\s*\\[\\s*(\\d+(?:\\.\\d+)?)\\s*,\\s*(\\d+(?:\\.\\d+)?)\\s*\\]\\s*\\}"), p13, 0, 2, 0);
            if (v3_23 == null) {
                String v13_18 = kotlin.sequences.SequencesKt___SequencesKt.B(kotlin.sequences.SequencesKt___SequencesKt.w(kotlin.text.Regex.findAll$default(new kotlin.text.Regex("(\\d+(?:\\.\\d+)?)"), p13, 0, 2, 0), com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1.INSTANCE));
                if (v13_18.size() >= 2) {
                    if (v13_18.size() < 4) {
                        if (v13_18.size() >= 2) {
                            String v3_34 = ((Number) v13_18.get(0)).floatValue();
                            String v13_22 = ((Number) v13_18.get(1)).floatValue();
                            Object[] v4_12 = (v3_34 - 1084227584);
                            float v5_5 = (v13_22 - 1084227584);
                            String v3_35 = (v3_34 + 1084227584);
                            String v13_23 = (v13_22 + 1084227584);
                            StringBuilder v6_9 = new StringBuilder();
                            v6_9.append("[{\"bbox_2d\": [");
                            v6_9.append(v4_12);
                            v6_9.append(", ");
                            v6_9.append(v5_5);
                            v6_9.append(", ");
                            v6_9.append(v3_35);
                            v6_9.append(", ");
                            v6_9.append(v13_23);
                            v6_9.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                            String v13_24 = v6_9.toString();
                            timber.log.Timber$b v2_8 = v2_2.v(p14);
                            String v3_38 = new StringBuilder();
                            v3_38.append("从2个数字提取中心点坐标：");
                            v3_38.append(v13_24);
                            Object[] v4_14 = new Object[0];
                            v2_8.a(v3_38.toString(), v4_14);
                            return v13_24;
                        }
                    } else {
                        String v3_40 = v13_18.get(0);
                        float v5_6 = v13_18.get(1);
                        Object[] v4_16 = v13_18.get(2);
                        String v13_25 = v13_18.get(3);
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("[{\"bbox_2d\": [");
                        v6_1.append(v3_40);
                        v6_1.append(", ");
                        v6_1.append(v5_6);
                        v6_1.append(", ");
                        v6_1.append(v4_16);
                        v6_1.append(", ");
                        v6_1.append(v13_25);
                        v6_1.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                        String v13_1 = v6_1.toString();
                        timber.log.Timber$b v2_0 = v2_2.v(p14);
                        String v3_2 = new StringBuilder();
                        v3_2.append("从数字序列提取4个坐标：");
                        v3_2.append(v13_1);
                        Object[] v4_2 = new Object[0];
                        v2_0.a(v3_2.toString(), v4_2);
                        return v13_1;
                    }
                }
                String v3_31 = new Object[0];
                v2_2.v(p14).a("无法从描述性文字中提取有效坐标", v3_31);
                return 0;
            } else {
                String v13_5 = Float.parseFloat(((String) v3_23.a().get(1)));
                String v3_8 = Float.parseFloat(((String) v3_23.a().get(2)));
                Object[] v4_3 = (v13_5 - 1084227584);
                float v5_1 = (v3_8 - 1084227584);
                String v13_6 = (v13_5 + 1084227584);
                String v3_9 = (v3_8 + 1084227584);
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("[{\"bbox_2d\": [");
                v6_3.append(v4_3);
                v6_3.append(", ");
                v6_3.append(v5_1);
                v6_3.append(", ");
                v6_3.append(v13_6);
                v6_3.append(", ");
                v6_3.append(v3_9);
                v6_3.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
                String v13_7 = v6_3.toString();
                timber.log.Timber$b v2_1 = v2_2.v(p14);
                String v3_11 = new StringBuilder();
                v3_11.append("从对象格式提取坐标：");
                v3_11.append(v13_7);
                Object[] v4_5 = new Object[0];
                v2_1.a(v3_11.toString(), v4_5);
                return v13_7;
            }
        } else {
            String v13_11 = Float.parseFloat(((String) v3_4.a().get(1)));
            Object[] v4_8 = Float.parseFloat(((String) v3_4.a().get(2)));
            StringBuilder v6_7 = Float.parseFloat(((String) v3_4.a().get(3)));
            String v3_16 = Float.parseFloat(((String) v3_4.a().get(4)));
            float v5_3 = new StringBuilder();
            v5_3.append("[{\"bbox_2d\": [");
            v5_3.append(v13_11);
            v5_3.append(", ");
            v5_3.append(v4_8);
            v5_3.append(", ");
            v5_3.append(v6_7);
            v5_3.append(", ");
            v5_3.append(v3_16);
            v5_3.append("], \"label\": \"AI识别结果\", \"type\": \"text\"}]");
            String v13_12 = v5_3.toString();
            timber.log.Timber$b v2_3 = v2_2.v(p14);
            String v3_19 = new StringBuilder();
            v3_19.append("从数组格式提取坐标：");
            v3_19.append(v13_12);
            Object[] v4_10 = new Object[0];
            v2_3.a(v3_19.toString(), v4_10);
            return v13_12;
        }
    }

    public static String i(String p14, boolean p15, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p16, boolean p17, boolean p18, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p19, String p20)
    {
        StringBuilder v1 = "重要约束：\n1. 必须严格按照指定文字进行识别，不能返回相似或相近的文字\n2. 如果屏幕上没有完全匹配的目标文字，必须返回\"未找到指定文字\"\n3. 绝对禁止返回不匹配的文字坐标\n4. label字段必须是屏幕上实际显示的文字，不能编造";
        if (!p17) {
            String v5_0;
            String v14_3 = com.yunke.rpa.business.scripts.aiimg.d.f("任务", p16, p14, p15, p19, p20);
            if (!p15) {
                v5_0 = "[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"找到的实际文字\", \"type\": \"text\"}]";
            } else {
                v5_0 = "[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"找到的实际文字\", \"type\": \"element\"}]";
            }
            if (p15) {
                v1 = "重要说明：\n1. 根据图片描述找到最相似的元素即可\n2. label字段填写实际看到的文字内容\n3. 如果完全找不到相关元素，返回\"未找到指定文字\"";
            }
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("\n");
            v2_2.append(v14_3);
            v2_2.append("\n找到返回：");
            v2_2.append(v5_0);
            v2_2.append("\n没找到返回：未找到指定文字\n\n");
            v2_2.append(v1);
            v2_2.append("\n\n");
            v2_2.append("注意：\n1. 坐标格式[左上角x,左上角y,右下角x,右下角y]，图片已按高度限制1000像素等比例缩放\n2. 必须返回标准JSON数组格式，不要将JSON对象作为字符串放在数组中\n3. 正确格式：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}]\n4. 错误格式：[\"{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}\"]\n5. 只返回JSON或\'未找到指定文字\'");
            v2_2.append("\n            ");
            return kotlin.text.StringsKt__IndentKt.f(v2_2.toString());
        } else {
            if (!p18) {
                String v14_9 = com.yunke.rpa.business.scripts.aiimg.d.f("第一步", p16, p14, p15, p19, p20);
                if (p15) {
                    v1 = "重要说明：\n1. 根据图片描述找到最相似的元素即可\n2. label字段填写实际看到的文字内容\n3. 如果完全找不到相关元素，返回\"未找到指定文字\"";
                }
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("\n第一步：");
                v2_4.append(v14_9);
                v2_4.append("\n");
                v2_4.append("找到目标以JSON格式输出bbox坐标:：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"实际文字\", \"type\": \"text\"}]");
                v2_4.append("\n\n");
                v2_4.append("第二步：没找到目标则检查明显弹窗，找到关闭按钮返回：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"按钮文字\", \"type\": \"popup_close\"}]");
                v2_4.append("\n\n");
                v2_4.append("如果两步都没找到任何内容，返回：未找到指定文字");
                v2_4.append("\n\n");
                v2_4.append(v1);
                v2_4.append("\n\n");
                v2_4.append("注意：\n1. 坐标格式[左上角x,左上角y,右下角x,右下角y]，图片已按高度限制1000像素等比例缩放\n2. 必须返回标准JSON数组格式，不要将JSON对象作为字符串放在数组中\n3. 正确格式：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}]\n4. 错误格式：[\"{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}\"]\n5. 只返回JSON或\'未找到指定文字\'");
                v2_4.append("\n                ");
                return kotlin.text.StringsKt__IndentKt.f(v2_4.toString());
            } else {
                String v14_14 = kotlin.text.StringsKt__StringsKt.m0(com.yunke.rpa.business.scripts.aiimg.d.f("", p16, p14, p15, p19, p20), "：");
                String v8_6 = new StringBuilder();
                v8_6.append("第二步：如果第一步没找到弹窗，");
                v8_6.append(v14_14);
                String v14_15 = v8_6.toString();
                if (p15) {
                    v1 = "重要说明：\n1. 根据图片描述找到最相似的元素即可\n2. label字段填写实际看到的文字内容\n3. 如果完全找不到相关元素，返回\"未找到指定文字\"";
                }
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append("\n");
                v2_6.append("第一步：检查明显弹窗（半透明遮罩、独立窗口），找到关闭按钮返回：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"按钮文字\", \"type\": \"popup_close\"}]");
                v2_6.append("\n\n");
                v2_6.append(v14_15);
                v2_6.append("\n");
                v2_6.append("找到目标以JSON格式输出bbox坐标:：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"实际文字\", \"type\": \"text\"}]");
                v2_6.append("\n\n");
                v2_6.append("如果两步都没找到任何内容，返回：未找到指定文字");
                v2_6.append("\n\n");
                v2_6.append(v1);
                v2_6.append("\n\n");
                v2_6.append("注意：\n1. 坐标格式[左上角x,左上角y,右下角x,右下角y]，图片已按高度限制1000像素等比例缩放\n2. 必须返回标准JSON数组格式，不要将JSON对象作为字符串放在数组中\n3. 正确格式：[{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}]\n4. 错误格式：[\"{\"bbox_2d\": [x1, y1, x2, y2], \"label\": \"文字\", \"type\": \"text\"}\"]\n5. 只返回JSON或\'未找到指定文字\'");
                v2_6.append("\n                ");
                return kotlin.text.StringsKt__IndentKt.f(v2_6.toString());
            }
        }
    }

    public static java.util.List j(com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel p22, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p23, String p24, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p25, String p26, String p27, float p28)
    {
        String v2_0 = p28;
        String v4_6 = "个元素";
        int v7_1 = 0;
        timber.log.Timber$b v0_32 = timber.log.Timber.a;
        java.util.ArrayList v9_0 = v0_32.v(p27);
        java.util.List v10_2 = p23.getDescription();
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v11_1 = new StringBuilder();
        v11_1.append("开始解析AI响应，查询区域：");
        v11_1.append(v10_2);
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v11_2 = new Object[0];
        v9_0.a(v11_1.toString(), v11_2);
        if (!p22.getChoices().isEmpty()) {
            java.util.ArrayList v9_10 = ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionChoiceModel) p22.getChoices().get(0));
            if (v9_10.getMessage() != null) {
                java.util.ArrayList v9_12 = v9_10.getMessage().getContent();
                if ((v9_12 != null) && (!kotlin.text.StringsKt__StringsKt.W(v9_12))) {
                    if (!com.yunke.rpa.business.scripts.aiimg.d.n(v9_12)) {
                        if ((kotlin.text.t.F(kotlin.text.StringsKt__StringsKt.T0(v9_12).toString(), "[", 0, 2, 0)) && (kotlin.text.t.t(kotlin.text.StringsKt__StringsKt.T0(v9_12).toString(), "]", 0, 2, 0))) {
                            try {
                                java.util.List v10_17 = new org.json.JSONArray(kotlin.text.StringsKt__StringsKt.T0(v9_12).toString());
                            } catch (timber.log.Timber$b v0_31) {
                                java.util.List v10_20 = timber.log.Timber.a.v(p27);
                                timber.log.Timber$b v0_33 = v0_31.getMessage();
                                StringBuilder v12_34 = new StringBuilder();
                                v12_34.append("数组格式检查失败，继续常规JSON解析：");
                                v12_34.append(v0_33);
                                StringBuilder v12_35 = new Object[0];
                                v10_20.a(v12_34.toString(), v12_35);
                            }
                            if (v10_17.length() == 1) {
                                java.util.List v10_18 = v10_17.getString(0);
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_18);
                                if (com.yunke.rpa.business.scripts.aiimg.d.n(v10_18)) {
                                    timber.log.Timber$b v0_26 = v0_32.v(p27);
                                    StringBuilder v12_26 = new StringBuilder();
                                    v12_26.append("AI以数组格式表示未找到指定文字：");
                                    v12_26.append(v10_18);
                                    StringBuilder v12_27 = new Object[0];
                                    v0_26.a(v12_26.toString(), v12_27);
                                    return 0;
                                }
                            }
                        }
                        timber.log.Timber$b v0_35 = com.yunke.rpa.business.scripts.aiimg.d.r(v9_12, p27);
                        if (v0_35 != null) {
                            int v16_0;
                            timber.log.Timber$b v0_20 = com.yunke.rpa.business.scripts.aiimg.d.t(v0_35, p27);
                            if ((v0_20 != null) && (!v0_20.isEmpty())) {
                                java.util.ArrayList v9_3 = timber.log.Timber.a.v(p27);
                                java.util.List v10_0 = v0_20.size();
                                StringBuilder v12_1 = new StringBuilder();
                                v12_1.append("解析得到");
                                v12_1.append(v10_0);
                                v12_1.append("个元素");
                                StringBuilder v12_2 = new Object[0];
                                v9_3.a(v12_1.toString(), v12_2);
                                java.util.ArrayList v9_5 = new java.util.ArrayList();
                                java.util.List v10_4 = new java.util.ArrayList();
                                StringBuilder v12_3 = v0_20.size();
                                int v13_1 = 0;
                                int v14_0 = 0;
                                while (v13_1 < v12_3) {
                                    String v15_0 = v0_20.get(v13_1);
                                    int v13_7 = (v13_1 + 1);
                                    v16_0 = v7_1;
                                    int v7_0 = (v14_0 + 1);
                                    if (v14_0 < 0) {
                                        kotlin.collections.o.s();
                                    }
                                    String v15_1 = ((kotlin.Triple) v15_0);
                                    int v14_2 = ((java.util.List) v15_1.component1());
                                    com.yunke.rpa.business.scripts.aiimg.TextMatchMode v11_4 = ((String) v15_1.component2());
                                    String v15_3 = ((String) v15_1.component3());
                                    Object[] v8_0 = timber.log.Timber.a;
                                    boolean v18 = v0_20;
                                    timber.log.Timber$b v0_14 = v8_0.v(p27);
                                    int v19 = v12_3;
                                    StringBuilder v12_6 = new StringBuilder();
                                    int v20 = v13_7;
                                    v12_6.append("处理第");
                                    v12_6.append(v7_0);
                                    v12_6.append("个元素 - 原始坐标（基于缩小图片）：");
                                    v12_6.append(v14_2);
                                    v12_6.append("，类型：");
                                    v12_6.append(v11_4);
                                    v12_6.append("，标签：");
                                    v12_6.append(v15_3);
                                    String v21_1 = v4_6;
                                    String v4_2 = new Object[0];
                                    v0_14.a(v12_6.toString(), v4_2);
                                    timber.log.Timber$b v0_15 = com.yunke.rpa.business.scripts.aiimg.d.k(v14_2, p27);
                                    String v4_3 = v8_0.v(p27);
                                    Object[] v8_2 = new StringBuilder();
                                    v8_2.append("第");
                                    v8_2.append(v7_0);
                                    v8_2.append("个元素修正后坐标：");
                                    v8_2.append(v0_15);
                                    StringBuilder v12_9 = new Object[0];
                                    v4_3.a(v8_2.toString(), v12_9);
                                    String v4_5 = new java.util.ArrayList(kotlin.collections.p.t(v0_15, 10));
                                    timber.log.Timber$b v0_16 = v0_15.iterator();
                                    while (v0_16.hasNext()) {
                                        v4_5.add(Float.valueOf((((Number) v0_16.next()).floatValue() * v2_0)));
                                    }
                                    timber.log.Timber$b v0_17 = timber.log.Timber.a;
                                    Object[] v8_7 = v0_17.v(p27);
                                    StringBuilder v12_11 = new StringBuilder();
                                    v12_11.append("第");
                                    v12_11.append(v7_0);
                                    v12_11.append("个元素缩放到原始尺寸的坐标：");
                                    v12_11.append(v4_5);
                                    v12_11.append("（缩放因子：");
                                    v12_11.append(v2_0);
                                    v12_11.append("）");
                                    int v14_3 = new Object[0];
                                    v8_7.a(v12_11.toString(), v14_3);
                                    if (!com.yunke.rpa.business.scripts.aiimg.d.p(v4_5, p27)) {
                                        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v11 = p25;
                                        timber.log.Timber$b v0_18 = v0_17.v(p27);
                                        Object[] v8_10 = new StringBuilder();
                                        v8_10.append("第");
                                        v8_10.append(v7_0);
                                        v8_10.append("个元素坐标无效：");
                                        v8_10.append(v4_5);
                                        v8_10.append("，跳过");
                                        Object[] v8_11 = new Object[0];
                                        v0_18.a(v8_10.toString(), v8_11);
                                    } else {
                                        String v2_13;
                                        Object[] v8_12 = v0_17.v(p27);
                                        StringBuilder v12_15 = new StringBuilder();
                                        v12_15.append("第");
                                        v12_15.append(v7_0);
                                        v12_15.append("个元素坐标有效：");
                                        v12_15.append(v4_5);
                                        v12_15.append("，类型：");
                                        v12_15.append(v11_4);
                                        int v14_4 = new Object[0];
                                        v8_12.a(v12_15.toString(), v14_4);
                                        Object[] v8_13 = v11_4.hashCode();
                                        if (v8_13 == -1662836996) {
                                            if (v11_4.equals("element")) {
                                                String v2_12 = p23.getDescription();
                                                Object[] v8_15 = new StringBuilder();
                                                v8_15.append("图片元素：");
                                                v8_15.append(v15_3);
                                                v8_15.append("（");
                                                v8_15.append(v2_12);
                                                v8_15.append("）");
                                                v2_13 = v8_15.toString();
                                            } else {
                                                String v2_18 = p23.getDescription();
                                                Object[] v8_21 = new StringBuilder();
                                                v8_21.append("AI识别：");
                                                v8_21.append(v15_3);
                                                v8_21.append("（");
                                                v8_21.append(v2_18);
                                                v8_21.append("）");
                                                v2_13 = v8_21.toString();
                                            }
                                        } else {
                                            if (v8_13 == 3556653) {
                                                if (v11_4.equals("text")) {
                                                    String v2_16 = p23.getDescription();
                                                    Object[] v8_17 = new StringBuilder();
                                                    v8_17.append("文字识别：");
                                                    v8_17.append(v15_3);
                                                    v8_17.append("（");
                                                    v8_17.append(v2_16);
                                                    v8_17.append("）");
                                                    v2_13 = v8_17.toString();
                                                } else {
                                                }
                                            } else {
                                                if (v8_13 == 876380325) {
                                                    if (v11_4.equals("popup_close")) {
                                                        Object[] v8_19 = p23.getDescription();
                                                        StringBuilder v12_23 = new StringBuilder();
                                                        v12_23.append("AI智能弹窗关闭：");
                                                        v12_23.append(v15_3);
                                                        v12_23.append("（");
                                                        v12_23.append(v8_19);
                                                        v12_23.append("）");
                                                        v2_13 = v12_23.toString();
                                                    } else {
                                                    }
                                                }
                                            }
                                        }
                                        Object[] v8_23 = new com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel(v11_4, v2_13, 1, kotlin.collections.CollectionsKt___CollectionsKt.H0(v4_5));
                                        v9_5.add(v8_23);
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v11_4, "popup_close")) {
                                            v11 = p25;
                                        } else {
                                            if (!com.yunke.rpa.business.scripts.aiimg.d.o(v15_3, p24, p25, p27)) {
                                                v2_0 = p28;
                                                v14_0 = v7_0;
                                                v7_1 = v16_0;
                                                v0_20 = v18;
                                                v12_3 = v19;
                                                v13_1 = v20;
                                                v4_6 = v21_1;
                                            } else {
                                            }
                                        }
                                        v10_4.add(v8_23);
                                        timber.log.Timber$b v0_19 = v0_17.v(p27);
                                        String v4_12 = new StringBuilder();
                                        v4_12.append("第");
                                        v4_12.append(v7_0);
                                        v4_12.append("个元素匹配目标文字：");
                                        v4_12.append(v15_3);
                                        Object[] v8_25 = new Object[0];
                                        v0_19.a(v4_12.toString(), v8_25);
                                    }
                                }
                                String v21_0 = v4_6;
                                v16_0 = v7_1;
                                if (!v9_5.isEmpty()) {
                                    if (v10_4.isEmpty()) {
                                        if (p26.length() <= 0) {
                                            Object[] v3_0 = new Object[0];
                                            timber.log.Timber.a.v(p27).a("文本查询模式：未找到精确匹配目标文字的元素，AI识别了其他内容，但不符合要求，返回null", v3_0);
                                            return v16_0;
                                        } else {
                                            Object[] v3_1 = new Object[0];
                                            timber.log.Timber.a.v(p27).a("图片查询模式：未找到精确匹配，但考虑到图片描述可能不够精确，返回第一个找到的元素作为备选", v3_1);
                                            v10_4 = kotlin.collections.n.e(kotlin.collections.CollectionsKt___CollectionsKt.c0(v9_5));
                                        }
                                    } else {
                                        timber.log.Timber$b v0_9 = timber.log.Timber.a.v(p27);
                                        String v2_3 = v10_4.size();
                                        Object[] v3_3 = new StringBuilder();
                                        v3_3.append("找到");
                                        v3_3.append(v2_3);
                                        v3_3.append("个匹配目标文字的元素，返回匹配结果");
                                        Object[] v3_4 = new Object[0];
                                        v0_9.a(v3_3.toString(), v3_4);
                                    }
                                    timber.log.Timber$b v0_11 = timber.log.Timber.a.v(p27);
                                    String v2_6 = v10_4.size();
                                    Object[] v3_6 = new StringBuilder();
                                    v3_6.append("最终返回");
                                    v3_6.append(v2_6);
                                    v3_6.append(v21_0);
                                    Object[] v3_7 = new Object[0];
                                    v0_11.a(v3_6.toString(), v3_7);
                                    return v10_4;
                                } else {
                                    Object[] v3_8 = new Object[0];
                                    timber.log.Timber.a.v(p27).a("所有元素的坐标都无效", v3_8);
                                    return v16_0;
                                }
                            } else {
                                v16_0 = 0;
                                Object[] v3_10 = new Object[0];
                                timber.log.Timber.a.v(p27).a("无法从JSON中解析坐标数据", v3_10);
                                return 0;
                            }
                        } else {
                            Object[] v3_11 = new Object[0];
                            timber.log.Timber.a.v(p27).a("无法从响应中提取有效的坐标信息", v3_11);
                            return 0;
                        }
                    } else {
                        Object[] v3_12 = new Object[0];
                        v0_32.v(p27).a("AI明确表示未找到指定文字", v3_12);
                        return 0;
                    }
                } else {
                    Object[] v3_13 = new Object[0];
                    v0_32.v(p27).a("AI响应内容为空，无法解析", v3_13);
                    return 0;
                }
            } else {
                Object[] v3_14 = new Object[0];
                v0_32.v(p27).a("AI响应message为空，无法解析", v3_14);
                return 0;
            }
        } else {
            Object[] v3_15 = new Object[0];
            v0_32.v(p27).a("AI响应choices为空，无法解析", v3_15);
            return 0;
        }
    }

    public static java.util.List k(java.util.List p13, String p14)
    {
        if (p13.size() == 4) {
            String v1_5 = ((Number) p13.get(0)).floatValue();
            String v2_3 = ((Number) p13.get(1)).floatValue();
            float v3_3 = ((Number) p13.get(2)).floatValue();
            float v4_3 = ((Number) p13.get(3)).floatValue();
            float v5 = Math.min(v1_5, v3_3);
            float v6 = Math.max(v1_5, v3_3);
            float v7 = Math.min(v2_3, v4_3);
            float v8 = Math.max(v2_3, v4_3);
            java.util.List v9_2 = kotlin.collections.o.m(new Float[] {Float.valueOf(v5), Float.valueOf(v7), Float.valueOf(v6), Float.valueOf(v8)}));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_2, p13)) {
                timber.log.Timber$b v13_3 = timber.log.Timber.a.v(p14);
                String v14_2 = new StringBuilder();
                v14_2.append("坐标顺序已修正：原始[");
                v14_2.append(v1_5);
                v14_2.append(", ");
                v14_2.append(v2_3);
                v14_2.append(", ");
                v14_2.append(v3_3);
                v14_2.append(", ");
                v14_2.append(v4_3);
                v14_2.append("] -> 修正后[");
                v14_2.append(v5);
                v14_2.append(", ");
                v14_2.append(v7);
                v14_2.append(", ");
                v14_2.append(v6);
                v14_2.append(", ");
                v14_2.append(v8);
                v14_2.append("]");
                Object[] v0_2 = new Object[0];
                v13_3.a(v14_2.toString(), v0_2);
            }
            return v9_2;
        } else {
            return p13;
        }
    }

    public static kotlin.Pair l(android.graphics.Bitmap p17, String p18)
    {
        try {
            android.graphics.Bitmap v10_5;
            timber.log.Timber$b v6_1 = timber.log.Timber.a;
            float v7_2 = v6_1.v(p18);
            int v8_6 = p17.getWidth();
            int v9_0 = p17.getHeight();
            android.graphics.Bitmap v10_1 = new StringBuilder();
            v10_1.append("原始图片尺寸：");
            v10_1.append(v8_6);
            v10_1.append("x");
            v10_1.append(v9_0);
            int v9_1 = new Object[0];
            v7_2.a(v10_1.toString(), v9_1);
            float v7_1 = com.yunke.rpa.business.scripts.aiimg.d.a(p17.getWidth(), p18, p17.getHeight());
            int v8_5 = ((int) (((float) p17.getWidth()) / v7_1));
            int v9_5 = ((int) (((float) p17.getHeight()) / v7_1));
            android.graphics.Bitmap v10_2 = v6_1.v(p18);
            String v11_2 = new StringBuilder();
            v11_2.append("基于高度限制的缩放因子：");
            v11_2.append(v7_1);
            v11_2.append("，缩放后图片尺寸：");
            v11_2.append(v8_5);
            v11_2.append("x");
            v11_2.append(v9_5);
            int v12_3 = new Object[0];
            v10_2.a(v11_2.toString(), v12_3);
        } catch (Exception v0_0) {
            int v16 = 1065353216;
            v10_5 = 0;
            Float v2_1 = timber.log.Timber.a.v(p18);
            Float v3_5 = v0_0.getMessage();
            String v5_4 = new StringBuilder();
            v5_4.append("图片转换base64异常：");
            v5_4.append(v3_5);
            Object[] v4_0 = new Object[0];
            v2_1.a(v5_4.toString(), v4_0);
            v0_0.printStackTrace();
            Exception v0_7 = new kotlin.Pair(0, Float.valueOf(v16));
            if (v10_5 != null) {
                if (v10_5 != p17) {
                    if (!v10_5.isRecycled()) {
                        v10_5.recycle();
                    }
                }
            }
            return v0_7;
        } catch (Exception v0_8) {
            String v5_5 = 0;
            if (v5_5 != null) {
                if (v5_5 != p17) {
                    if (!v5_5.isRecycled()) {
                        v5_5.recycle();
                    }
                }
            }
            throw v0_8;
        } catch (Exception v0_8) {
            v5_5 = v10_5;
        }
        if (v7_1 != 1065353216) {
            v10_5 = android.graphics.Bitmap.createScaledBitmap(p17, v8_5, v9_5, 1);
        } else {
            v10_5 = p17;
        }
        try {
            String v11_5 = new java.io.ByteArrayOutputStream();
            int v12_4 = android.graphics.Bitmap$CompressFormat.PNG;
            v10_5.compress(v12_4, 100, v11_5);
            String v13_2 = new kotlin.Triple(v12_4, "image/png", "无损");
            int v12_6 = ((String) v13_2.component2());
            String v13_4 = ((String) v13_2.component3());
            int v14_2 = v11_5.toByteArray();
            v11_5.close();
            String v11_7 = android.util.Base64.encodeToString(v14_2, 2);
            int v14_4 = new StringBuilder();
            v14_4.append("data:");
            v14_4.append(v12_6);
            v14_4.append(";base64,");
            v14_4.append(v11_7);
            String v11_8 = v14_4.toString();
            timber.log.Timber$b v6_2 = v6_1.v(p18);
            int v12_0 = p17.getWidth();
            int v14_0 = p17.getHeight();
            int v15_0 = v11_8.length();
            v16 = 1065353216;
            try {
                Float v3_1 = new StringBuilder();
                v3_1.append("图片处理完成 - 格式：PNG，原始尺寸：");
                v3_1.append(v12_0);
                v3_1.append("x");
                v3_1.append(v14_0);
                v3_1.append("，缩放因子：");
                v3_1.append(v7_1);
                v3_1.append("，缩放后尺寸：");
                v3_1.append(v8_5);
                v3_1.append("x");
                v3_1.append(v9_5);
                v3_1.append("，压缩：");
                v3_1.append(v13_4);
                v3_1.append("，base64长度：");
                v3_1.append(v15_0);
                Float v3_2 = new Object[0];
                v6_2.a(v3_1.toString(), v3_2);
                Exception v0_5 = new kotlin.Pair(v11_8, Float.valueOf(v7_1));
            } catch (Exception v0_0) {
            }
            if ((v10_5 != p17) && (!v10_5.isRecycled())) {
                v10_5.recycle();
            }
            return v0_5;
        } catch (Exception v0_0) {
            v16 = 1065353216;
        }
    }

    public static kotlin.Triple m(org.json.JSONObject p12, int p13, String p14)
    {
        String v6_7 = timber.log.Timber.a;
        Object[] v7_15 = v6_7.v(p14);
        String v8_0 = new StringBuilder();
        v8_0.append("解析第");
        v8_0.append(p13);
        v8_0.append("个JSON对象：");
        v8_0.append(p12);
        Float v9_5 = new Object[0];
        v7_15.a(v8_0.toString(), v9_5);
        if (!p12.has("bbox_2d")) {
            timber.log.Timber$b v12_5 = v6_7.v(p14);
            String v0_15 = new StringBuilder();
            v0_15.append("第");
            v0_15.append(p13);
            v0_15.append("个JSON对象中未找到bbox_2d字段，跳过");
            Object[] v1_5 = new Object[0];
            v12_5.a(v0_15.toString(), v1_5);
        } else {
            Object[] v1_7;
            kotlin.Triple v2_12 = p12.getJSONArray("bbox_2d");
            Object[] v7_9 = v6_7.v(p14);
            Float v9_9 = v2_12.length();
            Float v10_3 = new StringBuilder();
            v10_3.append("找到第");
            v10_3.append(p13);
            v10_3.append("个元素的bbox_2d字段，数组长度：");
            v10_3.append(v9_9);
            Float v10_4 = new Object[0];
            v7_9.a(v10_3.toString(), v10_4);
            if (!p12.has("type")) {
                Object[] v1_6 = v6_7.v(p14);
                Object[] v7_12 = new StringBuilder();
                v7_12.append("第");
                v7_12.append(p13);
                v7_12.append("个元素缺少type字段，使用默认值text");
                Float v9_12 = new Object[0];
                v1_6.a(v7_12.toString(), v9_12);
                v1_7 = "text";
            } else {
                v1_7 = p12.getString("type");
            }
            timber.log.Timber$b v12_6;
            if (!p12.has("label")) {
                v12_6 = "AI识别结果";
            } else {
                v12_6 = p12.getString("label");
            }
            String v0_17 = v6_7.v(p14);
            Object[] v7_17 = new StringBuilder();
            v7_17.append("第");
            v7_17.append(p13);
            v7_17.append("个元素 - 类型：");
            v7_17.append(v1_7);
            v7_17.append("，标签：");
            v7_17.append(v12_6);
            Float v9_15 = new Object[0];
            v0_17.a(v7_17.toString(), v9_15);
            if (v2_12.length() != 4) {
                if (v2_12.length() != 2) {
                    timber.log.Timber$b v12_1 = v6_7.v(p14);
                    String v0_1 = v2_12.length();
                    Object[] v1_2 = new StringBuilder();
                    v1_2.append("第");
                    v1_2.append(p13);
                    v1_2.append("个元素bbox_2d数组长度不支持：");
                    v1_2.append(v0_1);
                    v1_2.append("，跳过");
                    Object[] v1_3 = new Object[0];
                    v12_1.a(v1_2.toString(), v1_3);
                } else {
                    String v0_4 = ((float) v2_12.getDouble(0));
                    kotlin.Triple v2_1 = ((float) v2_12.getDouble(1));
                    String v0_8 = kotlin.collections.o.m(new Float[] {Float.valueOf((v0_4 - 1084227584)), Float.valueOf((v2_1 - 1084227584)), Float.valueOf((v0_4 + 1084227584)), Float.valueOf((v2_1 + 1084227584))}));
                    kotlin.Triple v2_4 = v6_7.v(p14);
                    String v6_1 = new StringBuilder();
                    v6_1.append("第");
                    v6_1.append(p13);
                    v6_1.append("个元素从2个坐标值扩展为矩形：");
                    v6_1.append(v0_8);
                    Object[] v7_4 = new Object[0];
                    v2_4.a(v6_1.toString(), v7_4);
                    return new kotlin.Triple(v0_8, v1_7, v12_6);
                }
            } else {
                String v0_10 = new java.util.ArrayList();
                String v6_3 = v2_12.length();
                Object[] v7_5 = 0;
                while (v7_5 < v6_3) {
                    v0_10.add(Float.valueOf(((float) v2_12.getDouble(v7_5))));
                    v7_5++;
                }
                kotlin.Triple v2_8 = timber.log.Timber.a.v(p14);
                String v6_5 = new StringBuilder();
                v6_5.append("第");
                v6_5.append(p13);
                v6_5.append("个元素成功解析bbox_2d坐标：");
                v6_5.append(v0_10);
                Object[] v7_7 = new Object[0];
                v2_8.a(v6_5.toString(), v7_7);
                return new kotlin.Triple(v0_10, v1_7, v12_6);
            }
        }
        return 0;
    }

    public static boolean n(String p7)
    {
        boolean v2 = "未找到";
        String v4 = "cannot find";
        java.util.Iterator v0_0 = kotlin.collections.o.m(new String[] {"未找到指定文字", "找不到"}));
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.text.StringsKt__StringsKt.I(p7, ((String) v0_1.next()), 1)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean o(String p5, String p6, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p7, String p8)
    {
        int v0_1;
        int v0_4 = com.yunke.rpa.business.scripts.aiimg.c.a[p7.ordinal()];
        if (v0_4 == 1) {
            v0_1 = kotlin.text.t.u(p5, p6, 0);
        } else {
            if (v0_4 == 2) {
                v0_1 = kotlin.text.StringsKt__StringsKt.I(p5, p6, 0);
            } else {
                if (v0_4 == 3) {
                    v0_1 = kotlin.text.t.D(p5, p6, 0);
                } else {
                    if (v0_4 == 4) {
                        v0_1 = kotlin.text.t.s(p5, p6, 0);
                    } else {
                        if (v0_4 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            try {
                                v0_1 = new kotlin.text.Regex(p6).matches(p5);
                            } catch (int v0_5) {
                                timber.log.Timber$b v1_5 = timber.log.Timber.a.v(p8);
                                int v0_6 = v0_5.getMessage();
                                Object[] v3_1 = new StringBuilder();
                                v3_1.append("正则表达式匹配异常：");
                                v3_1.append(v0_6);
                                Object[] v3_2 = new Object[0];
                                v1_5.a(v3_1.toString(), v3_2);
                                v0_1 = 0;
                            }
                        }
                    }
                }
            }
        }
        timber.log.Timber$b v8_1 = timber.log.Timber.a.v(p8);
        timber.log.Timber$b v1_9 = new StringBuilder();
        v1_9.append("文本匹配检查 - 标签：\"");
        v1_9.append(p5);
        v1_9.append("\"，目标：\"");
        v1_9.append(p6);
        v1_9.append("\"，模式：");
        v1_9.append(p7);
        v1_9.append("，结果：");
        v1_9.append(v0_1);
        Object[] v6_1 = new Object[0];
        v8_1.a(v1_9.toString(), v6_1);
        return v0_1;
    }

    public static boolean p(java.util.ArrayList p11, String p12)
    {
        if (p11.size() == 4) {
            Object[] v0_12 = ((Number) p11.get(0)).floatValue();
            float v3_2 = ((Number) p11.get(1)).floatValue();
            float v4_3 = ((Number) p11.get(2)).floatValue();
            String v11_8 = ((Number) p11.get(3)).floatValue();
            if ((v0_12 >= 0) && ((v3_2 >= 0) && ((v4_3 >= 0) && (v11_8 >= 0)))) {
                if ((v4_3 > v0_12) && (v11_8 > v3_2)) {
                    if ((v0_12 <= 1167867904) && ((v3_2 <= 1167867904) && ((v4_3 <= 1167867904) && (v11_8 <= 1167867904)))) {
                        float v5_10 = (v4_3 - v0_12);
                        float v6_6 = (v11_8 - v3_2);
                        if ((v5_10 >= 1065353216) && (v6_6 >= 1065353216)) {
                            timber.log.Timber$b v12_5 = timber.log.Timber.a.v(p12);
                            StringBuilder v7_5 = new StringBuilder();
                            v7_5.append("坐标验证通过：[");
                            v7_5.append(v0_12);
                            v7_5.append(", ");
                            v7_5.append(v3_2);
                            v7_5.append(", ");
                            v7_5.append(v4_3);
                            v7_5.append(", ");
                            v7_5.append(v11_8);
                            v7_5.append("]，宽度=");
                            v7_5.append(v5_10);
                            v7_5.append(", 高度=");
                            v7_5.append(v6_6);
                            Object[] v0_10 = new Object[0];
                            v12_5.a(v7_5.toString(), v0_10);
                            return 1;
                        } else {
                            String v11_12 = timber.log.Timber.a.v(p12);
                            timber.log.Timber$b v12_7 = new StringBuilder();
                            v12_7.append("矩形区域过小：宽度=");
                            v12_7.append(v5_10);
                            v12_7.append(", 高度=");
                            v12_7.append(v6_6);
                            Object[] v0_13 = new Object[0];
                            v11_12.a(v12_7.toString(), v0_13);
                            return 0;
                        }
                    } else {
                        timber.log.Timber$b v12_1 = timber.log.Timber.a.v(p12);
                        StringBuilder v1_2 = new StringBuilder();
                        v1_2.append("坐标值过大：[");
                        v1_2.append(v0_12);
                        v1_2.append(", ");
                        v1_2.append(v3_2);
                        v1_2.append(", ");
                        v1_2.append(v4_3);
                        v1_2.append(", ");
                        v1_2.append(v11_8);
                        v1_2.append("]");
                        Object[] v0_1 = new Object[0];
                        v12_1.a(v1_2.toString(), v0_1);
                        return 0;
                    }
                } else {
                    timber.log.Timber$b v12_2 = timber.log.Timber.a.v(p12);
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append("坐标顺序不正确：[");
                    v1_5.append(v0_12);
                    v1_5.append(", ");
                    v1_5.append(v3_2);
                    v1_5.append(", ");
                    v1_5.append(v4_3);
                    v1_5.append(", ");
                    v1_5.append(v11_8);
                    v1_5.append("]");
                    Object[] v0_2 = new Object[0];
                    v12_2.a(v1_5.toString(), v0_2);
                    return 0;
                }
            } else {
                timber.log.Timber$b v12_3 = timber.log.Timber.a.v(p12);
                StringBuilder v1_8 = new StringBuilder();
                v1_8.append("坐标包含负数：[");
                v1_8.append(v0_12);
                v1_8.append(", ");
                v1_8.append(v3_2);
                v1_8.append(", ");
                v1_8.append(v4_3);
                v1_8.append(", ");
                v1_8.append(v11_8);
                v1_8.append("]");
                Object[] v0_3 = new Object[0];
                v12_3.a(v1_8.toString(), v0_3);
                return 0;
            }
        } else {
            timber.log.Timber$b v12_4 = timber.log.Timber.a.v(p12);
            String v11_4 = p11.size();
            Object[] v0_6 = new StringBuilder();
            v0_6.append("坐标数组长度不正确：");
            v0_6.append(v11_4);
            Object[] v0_7 = new Object[0];
            v12_4.a(v0_6.toString(), v0_7);
            return 0;
        }
    }

    public static String q(String p3, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p4)
    {
        StringBuilder v4_5 = com.yunke.rpa.business.scripts.aiimg.c.a[p4.ordinal()];
        if (v4_5 != 1) {
            if (v4_5 == 2) {
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("包含");
                v4_1.append(p3);
                v4_1.append("的文字");
                p3 = v4_1.toString();
            } else {
                if (v4_5 == 3) {
                    StringBuilder v4_4 = new StringBuilder();
                    v4_4.append("以");
                    v4_4.append(p3);
                    v4_4.append("开头的文字");
                    return v4_4.toString();
                } else {
                    if (v4_5 == 4) {
                        StringBuilder v4_7 = new StringBuilder();
                        v4_7.append("以");
                        v4_7.append(p3);
                        v4_7.append("结尾的文字");
                        return v4_7.toString();
                    } else {
                        if (v4_5 != 5) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            StringBuilder v4_9 = new StringBuilder();
                            v4_9.append("匹配正则");
                            v4_9.append(p3);
                            v4_9.append("的文字");
                            return v4_9.toString();
                        }
                    }
                }
            }
        }
        return p3;
    }

    public static String r(String p6, String p7)
    {
        String v2_4 = timber.log.Timber.a;
        Object[] v3_16 = v2_4.v(p7);
        Object[] v4_9 = new StringBuilder();
        v4_9.append("开始解析AI响应内容：");
        v4_9.append(p6);
        String v5_0 = new Object[0];
        v3_16.a(v4_9.toString(), v5_0);
        Object[] v3_8 = kotlin.text.Regex.find$default(new kotlin.text.Regex("```json\\s*([\\s\\S]*?)\\s*```"), p6, 0, 2, 0);
        if (v3_8 == null) {
            Object[] v3_11 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\\{[\\s\\S]*?\\}\\s*\\]"), p6, 0, 2, 0);
            if (v3_11 == null) {
                Object[] v3_14 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\{[^}]*?\"bbox_2d\"[^}]*?\\}"), p6, 0, 2, 0);
                if (v3_14 == null) {
                    Object[] v3_15 = com.yunke.rpa.business.scripts.aiimg.d.h(p6, p7);
                    if (v3_15 == null) {
                        if (!com.yunke.rpa.business.scripts.aiimg.d.n(p6)) {
                            Object[] v3_17 = new Object[0];
                            v2_4.v(p7).a("未找到有效的坐标信息", v3_17);
                            return 0;
                        } else {
                            Object[] v3_18 = new Object[0];
                            v2_4.v(p7).a("AI明确表示未找到指定文字", v3_18);
                            return 0;
                        }
                    } else {
                        timber.log.Timber$b v6_12 = v2_4.v(p7);
                        String v2_8 = new StringBuilder();
                        v2_8.append("从描述性文字中提取坐标：");
                        v2_8.append(v3_15);
                        Object[] v4_10 = new Object[0];
                        v6_12.a(v2_8.toString(), v4_10);
                        return v3_15;
                    }
                } else {
                    timber.log.Timber$b v6_15 = kotlin.text.StringsKt__StringsKt.T0(v3_14.getValue()).toString();
                    Object[] v3_20 = new StringBuilder();
                    v3_20.append("[");
                    v3_20.append(v6_15);
                    v3_20.append("]");
                    timber.log.Timber$b v6_17 = v3_20.toString();
                    String v2_10 = v2_4.v(p7);
                    Object[] v3_22 = new StringBuilder();
                    v3_22.append("提取包含bbox_2d的对象并包装为数组：");
                    v3_22.append(v6_17);
                    Object[] v4_13 = new Object[0];
                    v2_10.a(v3_22.toString(), v4_13);
                    return v6_17;
                }
            } else {
                timber.log.Timber$b v6_20 = kotlin.text.StringsKt__StringsKt.T0(v3_11.getValue()).toString();
                String v2_11 = v2_4.v(p7);
                Object[] v3_25 = new StringBuilder();
                v3_25.append("直接提取JSON数组：");
                v3_25.append(v6_20);
                Object[] v4_1 = new Object[0];
                v2_11.a(v3_25.toString(), v4_1);
                return v6_20;
            }
        } else {
            timber.log.Timber$b v6_5 = kotlin.text.StringsKt__StringsKt.T0(((String) v3_8.a().get(1))).toString();
            String v2_0 = v2_4.v(p7);
            Object[] v3_3 = new StringBuilder();
            v3_3.append("从代码块中提取JSON：");
            v3_3.append(v6_5);
            Object[] v4_4 = new Object[0];
            v2_0.a(v3_3.toString(), v4_4);
            return v6_5;
        }
    }

    public static java.util.List s(String p12, String p13)
    {
        timber.log.Timber$b v0_9 = timber.log.Timber.a;
        kotlin.Triple v3_20 = v0_9.v(p13);
        String v4_10 = new StringBuilder();
        v4_10.append("尝试修复错误的JSON数组格式：");
        v4_10.append(p12);
        String v5_4 = new Object[0];
        v3_20.a(v4_10.toString(), v5_4);
        kotlin.Triple v3_15 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"(\\{.*?\\})\"\\s*\\]"), p12, 0, 2, 0);
        if (v3_15 != null) {
            kotlin.Triple v3_19 = ((String) v3_15.a().get(1));
            Object[] v6_2 = v0_9.v(p13);
            String[] v7_3 = new StringBuilder();
            v7_3.append("从错误格式中提取JSON对象：");
            v7_3.append(v3_19);
            int v8_2 = new Object[0];
            v6_2.a(v7_3.toString(), v8_2);
            try {
                kotlin.Triple v3_21 = com.yunke.rpa.business.scripts.aiimg.d.m(new org.json.JSONObject(v3_19), 1, p13);
            } catch (timber.log.Timber$b v0_11) {
                kotlin.Triple v3_23 = timber.log.Timber.a.v(p13);
                timber.log.Timber$b v0_12 = v0_11.getMessage();
                Object[] v6_6 = new StringBuilder();
                v6_6.append("解析提取的JSON对象失败：");
                v6_6.append(v0_12);
                Object[] v6_7 = new Object[0];
                v3_23.a(v6_6.toString(), v6_7);
            }
            if (v3_21 != null) {
                String[] v7_1 = new Object[0];
                v0_9.v(p13).a("成功修复并解析错误格式的JSON", v7_1);
                return kotlin.collections.n.e(v3_21);
            }
        }
        timber.log.Timber$b v0_15 = new kotlin.text.Regex("\"bbox_2d\"\\s*:\\s*\\[([^\\]]+)\\]");
        kotlin.Triple v3_26 = new kotlin.text.Regex("\"label\"\\s*:\\s*\"([^\"]+)\"");
        Object[] v6_10 = new kotlin.text.Regex("\"type\"\\s*:\\s*\"([^\"]+)\"");
        timber.log.Timber$b v0_16 = kotlin.text.Regex.find$default(v0_15, p12, 0, 2, 0);
        kotlin.Triple v3_27 = kotlin.text.Regex.find$default(v3_26, p12, 0, 2, 0);
        java.util.List v12_11 = kotlin.text.Regex.find$default(v6_10, p12, 0, 2, 0);
        if (v0_16 != null) {
            timber.log.Timber$b v0_21;
            Object[] v6_12 = ((String) v0_16.a().get(1));
            if (v3_27 == null) {
                v0_21 = "AI识别结果";
            } else {
                timber.log.Timber$b v0_19 = v3_27.a();
                if (v0_19 == null) {
                } else {
                    v0_21 = ((String) v0_19.get(1));
                    if (v0_21 == null) {
                    }
                }
            }
            java.util.List v12_14;
            if (v12_11 == null) {
                v12_14 = "text";
            } else {
                java.util.List v12_12 = v12_11.a();
                if (v12_12 == null) {
                } else {
                    v12_14 = ((String) v12_12.get(1));
                    if (v12_14 == null) {
                    }
                }
            }
            kotlin.Triple v3_0 = timber.log.Timber.a.v(p13);
            String v4_1 = new StringBuilder();
            v4_1.append("通过正则提取 - bbox: [");
            v4_1.append(v6_12);
            v4_1.append("], label: ");
            v4_1.append(v0_21);
            v4_1.append(", type: ");
            v4_1.append(v12_14);
            String v5_3 = new Object[0];
            v3_0.a(v4_1.toString(), v5_3);
            kotlin.Triple v3_2 = kotlin.text.StringsKt__StringsKt.z0(v6_12, new String[] {","}), 0, 0, 6, 0);
            String v4_5 = new java.util.ArrayList(kotlin.collections.p.t(v3_2, 10));
            kotlin.Triple v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                v4_5.add(Float.valueOf(Float.parseFloat(kotlin.text.StringsKt__StringsKt.T0(((String) v3_3.next())).toString())));
            }
            if (v4_5.size() == 4) {
                Object[] v6_0 = new Object[0];
                timber.log.Timber.a.v(p13).a("成功通过正则修复JSON格式", v6_0);
                return kotlin.collections.n.e(new kotlin.Triple(v4_5, v12_14, v0_21));
            }
        }
        kotlin.Triple v3_16 = new Object[0];
        timber.log.Timber.a.v(p13).a("修复错误JSON数组格式失败", v3_16);
        return 0;
    }

    public static java.util.ArrayList t(String p13, String p14)
    {
        Object[] v3_12 = timber.log.Timber.a;
        String v4_4 = v3_12.v(p14);
        String v5_8 = new StringBuilder();
        v5_8.append("开始解析JSON坐标和类型信息（多元素），内容：");
        v5_8.append(p13);
        int v6_0 = new Object[0];
        v4_4.a(v5_8.toString(), v6_0);
        String v4_1 = new java.util.ArrayList();
        String v5_5 = new org.json.JSONArray(p13);
        int v6_5 = v3_12.v(p14);
        String v7_5 = v5_5.length();
        timber.log.Timber$b v8_3 = new StringBuilder();
        v8_3.append("成功解析为JSON数组，长度：");
        v8_3.append(v7_5);
        timber.log.Timber$b v8_4 = new Object[0];
        v6_5.a(v8_3.toString(), v8_4);
        if (v5_5.length() != 0) {
            Object[] v3_13 = v5_5.length();
            int v6_1 = 0;
            while (v6_1 < v3_13) {
                try {
                    String v7_14 = v5_5.get(v6_1);
                    timber.log.Timber$b v8_13 = timber.log.Timber.a.v(p14);
                    Object[] v9_11 = (v6_1 + 1);
                    StringBuilder v10_1 = v7_14.getClass().getSimpleName();
                    Object[] v11_1 = new StringBuilder();
                    v11_1.append("数组第");
                    v11_1.append(v9_11);
                    v11_1.append("个元素类型：");
                    v11_1.append(v10_1);
                    v11_1.append("，内容：");
                    v11_1.append(v7_14);
                    Object[] v9_2 = new Object[0];
                    v8_13.a(v11_1.toString(), v9_2);
                } catch (String v7_1) {
                    timber.log.Timber$b v8_1 = timber.log.Timber.a.v(p14);
                    Object[] v9_3 = (v6_1 + 1);
                    String v7_2 = v7_1.getMessage();
                    StringBuilder v10_3 = new StringBuilder();
                    v10_3.append("获取数组第");
                    v10_3.append(v9_3);
                    v10_3.append("个元素失败：");
                    v10_3.append(v7_2);
                    Object[] v9_5 = new Object[0];
                    v8_1.a(v10_3.toString(), v9_5);
                }
                v6_1++;
            }
            Object[] v3_14 = v5_5.length();
            int v6_7 = 0;
            while (v6_7 < v3_14) {
                String v7_7 = v5_5.getJSONObject(v6_7);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_7);
                String v7_8 = com.yunke.rpa.business.scripts.aiimg.d.m(v7_7, (v6_7 + 1), p14);
            }
            if (!v4_1.isEmpty()) {
                String v13_9 = timber.log.Timber.a.v(p14);
                timber.log.Timber$b v0_12 = v4_1.size();
                Object[] v3_7 = new StringBuilder();
                v3_7.append("成功解析");
                v3_7.append(v0_12);
                v3_7.append("个元素的坐标数据");
                Object[] v3_8 = new Object[0];
                v13_9.a(v3_7.toString(), v3_8);
                return v4_1;
            } else {
                Object[] v3_9 = new Object[0];
                timber.log.Timber.a.v(p14).a("未解析到任何有效的坐标数据", v3_9);
                return 0;
            }
        } else {
            String v5_1 = new Object[0];
            v3_12.v(p14).a("JSON数组为空，无坐标数据", v5_1);
            return 0;
        }
    }

    public static java.util.List u(String p12, String p13)
    {
        timber.log.Timber$b v0_7 = timber.log.Timber.a;
        int v5_1 = new Object[0];
        v0_7.v(p13).a("尝试解析字符串化JSON数组格式", v5_1);
        Object[] v3_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"([^\"]+)\"\\s*\\]"), p12, 0, 2, 0);
        if (v3_5 != null) {
            Object[] v3_9 = kotlin.text.t.B(((String) v3_5.a().get(1)), "\\\"", "\"", 0, 4, 0);
            timber.log.Timber$b v0_8 = v0_7.v(p13);
            Object[] v6_3 = new StringBuilder();
            v6_3.append("从字符串化数组中提取JSON：");
            v6_3.append(v3_9);
            String v7_2 = new Object[0];
            v0_8.a(v6_3.toString(), v7_2);
            try {
                timber.log.Timber$b v0_11 = com.yunke.rpa.business.scripts.aiimg.d.m(new org.json.JSONObject(v3_9), 1, p13);
            } catch (timber.log.Timber$b v0_12) {
                Object[] v3_12 = timber.log.Timber.a.v(p13);
                timber.log.Timber$b v0_13 = v0_12.getMessage();
                Object[] v6_6 = new StringBuilder();
                v6_6.append("解析提取的JSON字符串失败：");
                v6_6.append(v0_13);
                Object[] v6_7 = new Object[0];
                v3_12.a(v6_6.toString(), v6_7);
            }
            if (v0_11 != null) {
                return kotlin.collections.n.e(v0_11);
            }
        }
        String v12_10 = kotlin.text.Regex.find$default(new kotlin.text.Regex("\\[\\s*\"\\{([^}]+)\\}\"\\s*\\]"), p12, 0, 2, 0);
        if (v12_10 != null) {
            String v12_13 = ((String) v12_10.a().get(1));
            timber.log.Timber$b v0_18 = new StringBuilder();
            v0_18.append("{");
            v0_18.append(v12_13);
            v0_18.append("}");
            String v12_15 = v0_18.toString();
            timber.log.Timber$b v0_20 = timber.log.Timber.a.v(p13);
            Object[] v3_17 = new StringBuilder();
            v3_17.append("从转义字符串数组中重构JSON：");
            v3_17.append(v12_15);
            String v4_5 = new Object[0];
            v0_20.a(v3_17.toString(), v4_5);
            try {
                String v12_16 = com.yunke.rpa.business.scripts.aiimg.d.m(new org.json.JSONObject(v12_15), 1, p13);
            } catch (timber.log.Timber$b v0_23) {
                String v12_17 = v0_23;
                timber.log.Timber$b v0_0 = timber.log.Timber.a.v(p13);
                String v12_1 = v12_17.getMessage();
                Object[] v3_2 = new StringBuilder();
                v3_2.append("解析重构的JSON字符串失败：");
                v3_2.append(v12_1);
                Object[] v3_3 = new Object[0];
                v0_0.a(v3_2.toString(), v3_3);
            }
            if (v12_16 != null) {
                return kotlin.collections.n.e(v12_16);
            }
        }
        Object[] v3_6 = new Object[0];
        timber.log.Timber.a.v(p13).a("字符串化JSON数组格式解析失败", v3_6);
        return 0;
    }

    public final Object b(String p23, android.graphics.Bitmap p24, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p25, boolean p26, String p27, boolean p28, String p29, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p30, String p31, int p32, long p33, kotlin.coroutines.jvm.internal.ContinuationImpl p35)
    {
        String v3_1;
        boolean v2_2;
        if (!(p35 instanceof com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionAdvanced$1)) {
            v3_1 = this;
            v2_2 = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionAdvanced$1(this, p35);
        } else {
            v2_2 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionAdvanced$1) p35);
            String v3_7 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionAdvanced$1) p35).label;
            if ((v3_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionAdvanced$1) p35).label = (v3_7 - -2147483648);
                v3_1 = this;
            }
        }
        int v13_3;
        String v6_3;
        String v6_4;
        boolean v1_1;
        String v11_0;
        float v17_1;
        int v14_0;
        String v11_1;
        float v17_2;
        boolean v1_3;
        java.util.List v8_0;
        Object v0_11;
        boolean v1_5;
        Object v0_12;
        java.util.List v8_2;
        float v34_1;
        String v7_0;
        String v3_0;
        java.util.List v8_3;
        String v18_0;
        int v35_1;
        boolean v15_0;
        long v19_1;
        boolean v4_0;
        float v28_1;
        long v10_0;
        String v7_2;
        boolean v4_1;
        String v7_3;
        boolean v15_3;
        long v12_3;
        long v10_2;
        boolean v9_1;
        boolean v15_4;
        long v12_4;
        boolean v9_2;
        long v10_3;
        boolean v2_1;
        Object v0_2;
        float v17_0;
        String v5_0;
        boolean v2_3;
        String v5_1;
        String v3_4;
        boolean v9_5;
        String v6_0;
        boolean v2_4;
        String v5_2;
        int v13_1;
        int v13_2;
        Object v24_1;
        String v6_2;
        boolean v1_4 = v2_2.result;
        boolean v4_2 = kotlin.coroutines.intrinsics.a.e();
        String v5_3 = v2_2.label;
        if (v5_3 == null) {
            String v5_9;
            v35_1 = 0;
            kotlin.e.b(v1_4);
            boolean v1_8 = timber.log.Timber.a.v(p29);
            if (p28 == 0) {
                v5_9 = "否";
            } else {
                v5_9 = "是";
            }
            String v6_6 = new StringBuilder();
            v6_6.append("准备接口获取第");
            v6_6.append(0);
            v6_6.append("次（高级版，弹窗优先：");
            v6_6.append(v5_9);
            v6_6.append("）");
            String v6_7 = new Object[0];
            v1_8.a(v6_6.toString(), v6_7);
            v1_5 = p24;
            String v5_14 = com.yunke.rpa.business.scripts.aiimg.d.l(p24, p29);
            String v6_9 = ((String) v5_14.component1());
            float vtmp12 = ((Number) v5_14.component2()).floatValue();
            if (v6_9 != null) {
                v7_3 = p28;
                v9_2 = p30;
                v10_3 = p31;
                v11_1 = p32;
                v12_3 = p33;
                v8_3 = p29;
                v15_4 = v2_2;
                v17_2 = v4_2;
                v34_1 = vtmp12;
                v4_1 = v6_9;
                v14_0 = 0;
                v0_12 = p23;
                v2_4 = p25;
                v5_2 = p26;
                v6_4 = p27;
                if (v14_0 >= v11_1) {
                    return v35_1;
                } else {
                    v15_4.L$0 = v3_1;
                    v15_4.L$1 = v0_12;
                    v15_4.L$2 = v1_5;
                    v15_4.L$3 = v2_4;
                    v15_4.L$4 = v6_4;
                    v15_4.L$5 = v8_3;
                    v15_4.L$6 = v9_2;
                    v15_4.L$7 = v10_3;
                    v15_4.L$8 = v4_1;
                    v15_4.Z$0 = v5_2;
                    v15_4.Z$1 = v7_3;
                    v15_4.I$0 = v11_1;
                    v15_4.J$0 = v12_3;
                    v15_4.I$1 = v14_0;
                    Object v23_2 = v0_12;
                    v15_4.F$0 = v34_1;
                    v15_4.label = 1;
                    Object v24_3 = v1_5;
                    float v25_1 = v2_4;
                    Object v22_2 = v3_1;
                    boolean v32_1 = v4_1;
                    boolean v26_1 = v5_2;
                    boolean v27_1 = v6_4;
                    float v28_2 = v7_3;
                    int v29_1 = v8_3;
                    long v30_1 = v9_2;
                    boolean v31_1 = v10_3;
                    boolean v33_1 = v15_4;
                    boolean v1_6 = v22_2.c(v23_2, v24_3, v25_1, v26_1, v27_1, v28_2, v29_1, v30_1, v31_1, v32_1, v33_1);
                    v8_0 = v24_3;
                    v6_0 = v17_2;
                    if (v1_6 != v6_0) {
                        v28_1 = v34_1;
                        v24_1 = v23_2;
                        v0_2 = v22_2;
                        v7_0 = v28_2;
                        v3_0 = v1_6;
                        v1_1 = v32_1;
                        v4_0 = v33_1;
                        v2_1 = v31_1;
                        v9_5 = v26_1;
                        v17_0 = v25_1;
                        v15_0 = v27_1;
                        v5_0 = v11_1;
                        v10_0 = v12_3;
                        v12_4 = v30_1;
                        v13_3 = v29_1;
                        String v3_6 = ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) v3_0);
                        if (v3_6 == null) {
                            float v17_4 = v6_0;
                            v6_3 = v17_0;
                            v13_2 = v12_4;
                            long v12_5 = v15_0;
                            boolean v15_6 = v13_3;
                            v3_4 = v24_1;
                            Object v22_5 = v10_0;
                            long v10_6 = timber.log.Timber.a.v(v15_6);
                            String v11_2 = (v14_0 + 1);
                            Object v24_4 = v5_0;
                            String v5_6 = new StringBuilder();
                            String v18_2 = v7_0;
                            v5_6.append("新AI接口获取数据失败或超时，尝试第");
                            v5_6.append(v11_2);
                            v5_6.append("次重试");
                            String v11_3 = new Object[0];
                            v10_6.a(v5_6.toString(), v11_3);
                            if (v14_0 >= (v24_4 - 1)) {
                                v11_1 = v24_4;
                                v10_2 = v8_0;
                                v18_0 = v1_1;
                                v1_3 = v17_4;
                                v17_1 = v2_1;
                                v0_12 = v3_4;
                                v3_1 = v0_2;
                                v2_3 = v28_1;
                                v19_1 = v22_5;
                                v7_3 = v18_2;
                                v5_2 = v9_5;
                                v9_1 = v12_5;
                                v8_3 = v15_6;
                                v4_1 = v18_0;
                                v17_2 = v1_3;
                                v1_5 = v10_2;
                                v10_3 = v17_1;
                                v34_1 = v2_3;
                                v2_4 = v6_3;
                                v6_4 = v9_1;
                                v9_2 = v13_2;
                                v14_0++;
                                v12_3 = v19_1;
                                v15_4 = v4_0;
                            } else {
                                v4_0.L$0 = v0_2;
                                v4_0.L$1 = v3_4;
                                v4_0.L$2 = v8_0;
                                v4_0.L$3 = v6_3;
                                v4_0.L$4 = v12_5;
                                v4_0.L$5 = v15_6;
                                v4_0.L$6 = v13_2;
                                v4_0.L$7 = v2_1;
                                v4_0.L$8 = v1_1;
                                v4_0.Z$0 = v9_5;
                                String v5_11 = v18_2;
                                v4_0.Z$1 = v5_11;
                                String v11_4 = v24_4;
                                v4_0.I$0 = v11_4;
                                v10_2 = v8_0;
                                String v7_10 = v22_5;
                                v4_0.J$0 = v7_10;
                                v4_0.I$1 = v14_0;
                                Object v22_7 = v0_2;
                                v4_0.F$0 = v28_1;
                                v4_0.label = 2;
                                v18_0 = v1_1;
                                v1_3 = v17_4;
                                if (kotlinx.coroutines.DelayKt.b(v7_10, v4_0) != v1_3) {
                                    v0_11 = v22_7;
                                    v17_1 = v2_1;
                                    v2_3 = v28_1;
                                    v13_1 = v5_11;
                                    v5_1 = v11_4;
                                    v8_2 = v6_3;
                                    v6_2 = v13_2;
                                    v7_2 = v15_6;
                                    v15_3 = v9_5;
                                    v9_1 = v12_5;
                                    v11_0 = v7_10;
                                    v3_1 = v0_11;
                                    v0_12 = v3_4;
                                    v13_2 = v6_2;
                                    v6_3 = v8_2;
                                    v8_3 = v7_2;
                                    v7_3 = v13_1;
                                    v19_1 = v11_0;
                                    v11_1 = v5_1;
                                    v5_2 = v15_3;
                                }
                            }
                        } else {
                            v0_2.getClass();
                            return com.yunke.rpa.business.scripts.aiimg.d.j(v3_6, v17_0, v24_1, v12_4, v15_0, v13_3, v28_1);
                        }
                    } else {
                        v1_3 = v6_0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            if (v5_3 == 1) {
                v35_1 = 0;
                String v3_8 = v2_2.I$1;
                String v5_18 = v2_2.J$0;
                String v7_13 = v2_2.I$0;
                java.util.List v8_5 = v2_2.Z$1;
                v9_5 = v2_2.Z$0;
                long v10_8 = ((String) v2_2.L$8);
                String v11_6 = ((String) v2_2.L$7);
                v12_4 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v2_2.L$6);
                v13_3 = ((String) v2_2.L$5);
                int v14_5 = ((String) v2_2.L$4);
                boolean v15_8 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v2_2.L$3);
                Object v22_9 = v2_2.F$0;
                Object v23_4 = ((android.graphics.Bitmap) v2_2.L$2);
                v24_1 = ((String) v2_2.L$1);
                v0_2 = ((com.yunke.rpa.business.scripts.aiimg.d) v2_2.L$0);
                kotlin.e.b(v1_4);
                v28_1 = v22_9;
                v17_0 = v15_8;
                v15_0 = v14_5;
                v14_0 = v3_8;
                v3_0 = v1_4;
                v1_1 = v10_8;
                v8_0 = v23_4;
                v4_0 = v2_2;
                v2_1 = v11_6;
                v10_0 = v5_18;
                v5_0 = v7_13;
                v7_0 = v8_5;
                v6_0 = v4_2;
            } else {
                if (v5_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    String v3_2 = v2_2.I$1;
                    long v10_1 = v2_2.J$0;
                    v5_1 = v2_2.I$0;
                    long v12_0 = v2_2.Z$1;
                    int v13_0 = v2_2.Z$0;
                    int v14_2 = ((String) v2_2.L$8);
                    boolean v15_2 = ((String) v2_2.L$7);
                    v35_1 = 0;
                    v6_2 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v2_2.L$6);
                    v7_2 = ((String) v2_2.L$5);
                    v9_1 = ((String) v2_2.L$4);
                    v8_2 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v2_2.L$3);
                    Object v22_1 = v2_2.F$0;
                    Object v23_1 = ((android.graphics.Bitmap) v2_2.L$2);
                    Object v24_2 = ((String) v2_2.L$1);
                    v0_11 = ((com.yunke.rpa.business.scripts.aiimg.d) v2_2.L$0);
                    kotlin.e.b(v1_4);
                    v1_3 = v4_2;
                    v18_0 = v14_2;
                    v17_1 = v15_2;
                    v4_0 = v2_2;
                    v14_0 = v3_2;
                    v15_3 = v13_0;
                    v2_3 = v22_1;
                    v3_4 = v24_2;
                    v13_1 = v12_0;
                    v11_0 = v10_1;
                    v10_2 = v23_1;
                }
            }
        }
        return v1_3;
    }

    public final Object c(String p19, android.graphics.Bitmap p20, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p21, boolean p22, String p23, boolean p24, String p25, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p26, String p27, String p28, kotlin.coroutines.jvm.internal.ContinuationImpl p29)
    {
        String v1_1;
        String v3_0 = p25;
        if (!(p29 instanceof com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1)) {
            v1_1 = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1(this, p29);
        } else {
            v1_1 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1) p29);
            Object[] v2_6 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1) p29).label;
            if ((v2_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1) p29).label = (v2_6 - -2147483648);
            }
        }
        String v1_11;
        com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$1 v12 = v1_1;
        Exception v0_1 = v12.result;
        Object v13 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = v12.label;
        try {
            if (v1_2 == null) {
                String v1_4;
                kotlin.e.b(v0_1);
                Exception v0_3 = timber.log.Timber.a.v(p25);
                if (!p24) {
                    v1_4 = "否";
                } else {
                    v1_4 = "是";
                }
                Object[] v2_3 = new StringBuilder();
                v2_3.append("新AI接口请求，弹窗优先：");
                v2_3.append(v1_4);
                Object[] v2_4 = new Object[0];
                v0_3.a(v2_3.toString(), v2_4);
                try {
                    Exception v0_7 = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getNewAiPositionWithTimeoutAdvanced$2(p28, p20, p25, p19, p21, p22, p23, p24, p26, p27, 0);
                    v12.L$0 = p25;
                    v12.label = 1;
                    v0_1 = kotlinx.coroutines.TimeoutKt.c(java.util.concurrent.TimeUnit.SECONDS.toMillis(30), v0_7, v12);
                } catch (kotlinx.coroutines.TimeoutCancellationException) {
                    v1_11 = p25;
                    String v1_16 = new Object[0];
                    timber.log.Timber.a.v(v1_11).a("新AI接口请求超时（30秒内未返回）", v1_16);
                } catch (Exception v0_8) {
                    String v1_15 = timber.log.Timber.a.v(v3_0);
                    Exception v0_12 = v0_8.getMessage();
                    Object[] v2_8 = new StringBuilder();
                    v2_8.append("新AI接口请求异常：");
                    v2_8.append(v0_12);
                    Object[] v2_9 = new Object[0];
                    v1_15.a(v2_8.toString(), v2_9);
                }
                if (v0_1 != v13) {
                    v1_11 = p25;
                    return ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) v0_1);
                } else {
                    return v13;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_11 = ((String) v12.L$0);
                    kotlin.e.b(v0_1);
                    return ((com.yunke.rpa.business.scripts.aiimg.model.AiVisionResponseModel) v0_1);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
        } catch (Exception v0_8) {
            v3_0 = v1_11;
        }
        return 0;
    }

    public final Object d(String p23, String p24, android.content.Context p25, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p26, boolean p27, String p28, boolean p29, String p30, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p31, String p32, kotlin.coroutines.jvm.internal.ContinuationImpl p33)
    {
        com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1 v7_0;
        String v4_2 = p29;
        if (!(p33 instanceof com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1)) {
            v7_0 = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1(this, p33);
        } else {
            v7_0 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1) p33);
            Object v8_0 = ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1) p33).label;
            if ((v8_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$getBitMapWithNewApiAdvanced$1) p33).label = (v8_0 - -2147483648);
            }
        }
        String v4_5;
        Object v11_1;
        String v10_1;
        String v2_3;
        Object v11_2;
        String v5_0;
        Object v11_4;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v0_1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v0_3;
        Object v8_3;
        String v5_3;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v3_1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v0_6;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v13_2;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v3_3;
        com.yunke.rpa.business.scripts.aiimg.d v12_1;
        IllegalStateException v14_4;
        String v9_4;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v13_4;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v6_1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_0;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v6_3;
        String v1_1;
        com.yunke.rpa.business.scripts.aiimg.d v12_5;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v13_8;
        String v4_3;
        String v2_1;
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v6_2 = v7_0.result;
        Object v8_2 = kotlin.coroutines.intrinsics.a.e();
        String v9_9 = v7_0.label;
        if (v9_9 == null) {
            String v10_13;
            kotlin.e.b(v6_2);
            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v6_5 = timber.log.Timber.a.v(p30);
            String v9_15 = p26.getDescription();
            if (!p27) {
                v10_13 = "关闭";
            } else {
                v10_13 = "开启";
            }
            Object v11_7;
            if (!p29) {
                v11_7 = "否";
            } else {
                v11_7 = "是";
            }
            com.yunke.rpa.business.scripts.aiimg.d v12_12 = new StringBuilder();
            v12_12.append("开始获取屏幕文字位置（新API高级版），页面：");
            v12_12.append(p23);
            v12_12.append("，查找文字：");
            v12_12.append(p24);
            v12_12.append("，查询区域：");
            v12_12.append(v9_15);
            v12_12.append("，弹窗检测：");
            v12_12.append(v10_13);
            v12_12.append("，弹窗优先：");
            v12_12.append(v11_7);
            Object v11_8 = new Object[0];
            v6_5.a(v12_12.toString(), v11_8);
            if (p25 != null) {
                v7_0.L$0 = this;
                v7_0.L$1 = p24;
                v7_0.L$2 = p25;
                v6_1 = p26;
                v7_0.L$3 = p26;
                v7_0.L$4 = p28;
                v7_0.L$5 = p30;
                v7_0.L$6 = p31;
                v7_0.L$7 = p32;
                v7_0.Z$0 = p27;
                v7_0.Z$1 = p29;
                v7_0.label = 1;
                com.yunke.rpa.business.scripts.aiimg.d v12_14 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$showOrHide$2(0, 0), v7_0);
                if (v12_14 != kotlin.coroutines.intrinsics.a.e()) {
                    v12_14 = kotlin.l.a;
                }
                if (v12_14 != v8_2) {
                    v11_1 = p24;
                    v1_1 = p27;
                    v3_1 = p31;
                    v10_1 = p25;
                    v2_1 = p32;
                    v12_1 = this;
                    v0_1 = p30;
                    v5_0 = p28;
                    v7_0.L$0 = v12_1;
                    v7_0.L$1 = v11_1;
                    v7_0.L$2 = v10_1;
                    v7_0.L$3 = v6_1;
                    v7_0.L$4 = v5_0;
                    v7_0.L$5 = v0_1;
                    v7_0.L$6 = v3_1;
                    v7_0.L$7 = v2_1;
                    v7_0.Z$0 = v1_1;
                    v7_0.Z$1 = v4_2;
                    v7_0.label = 2;
                    v9_4 = 0;
                    if (kotlinx.coroutines.DelayKt.b(1000, v7_0) != v8_2) {
                        v4_3 = v0_1;
                        v0_3 = v4_2;
                        v13_2 = v11_1;
                        v11_2 = v12_1;
                        String v10_4 = com.yunke.base.utils.q.a.c(v10_1);
                        if (v10_4 != null) {
                            v7_0.L$0 = v11_2;
                            v7_0.L$1 = v13_2;
                            v7_0.L$2 = v6_1;
                            v7_0.L$3 = v5_0;
                            v7_0.L$4 = v4_3;
                            v7_0.L$5 = v3_1;
                            v7_0.L$6 = v2_1;
                            v7_0.L$7 = v10_4;
                            v7_0.Z$0 = v1_1;
                            v7_0.Z$1 = v0_3;
                            v7_0.label = 3;
                            if (kotlinx.coroutines.DelayKt.b(500, v7_0) != v8_2) {
                                v12_5 = v13_2;
                                v13_4 = v11_2;
                                v11_4 = v6_1;
                                v6_3 = v5_0;
                                v5_3 = v4_3;
                                v4_5 = v3_1;
                                v3_3 = v2_1;
                                v2_3 = v10_4;
                                v7_0.L$0 = v13_4;
                                v7_0.L$1 = v12_5;
                                v7_0.L$2 = v11_4;
                                v7_0.L$3 = v6_3;
                                v7_0.L$4 = v5_3;
                                v7_0.L$5 = v4_5;
                                v7_0.L$6 = v3_3;
                                v7_0.L$7 = v2_3;
                                v7_0.Z$0 = v1_1;
                                v7_0.Z$1 = v0_3;
                                v7_0.label = 4;
                                v13_4.getClass();
                                v15_0 = v9_4;
                                String v9_11 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$showOrHide$2(1, v15_0), v7_0);
                                if (v9_11 != kotlin.coroutines.intrinsics.a.e()) {
                                    v9_11 = kotlin.l.a;
                                }
                                if (v9_11 != v8_2) {
                                    v14_4 = v0_3;
                                    v0_6 = v8_2;
                                    v8_3 = v13_4;
                                    v13_8 = v6_3;
                                    String v10_12 = v2_3;
                                    String v17 = v3_3;
                                    String v9_14 = v12_5;
                                    com.yunke.rpa.business.scripts.aiimg.d v12_10 = v1_1;
                                    v7_0.L$0 = v15_0;
                                    v7_0.L$1 = v15_0;
                                    v7_0.L$2 = v15_0;
                                    v7_0.L$3 = v15_0;
                                    v7_0.L$4 = v15_0;
                                    v7_0.L$5 = v15_0;
                                    v7_0.L$6 = v15_0;
                                    v7_0.L$7 = v15_0;
                                    v7_0.label = 5;
                                    String v1_4 = v8_3.b(v9_14, v10_12, v11_4, v12_10, v13_8, v14_4, v5_3, v4_5, v17, 1, 2000, v7_0);
                                    if (v1_4 != v0_6) {
                                        return v1_4;
                                    }
                                } else {
                                    v0_6 = v8_2;
                                }
                            }
                        } else {
                            String v1_2 = new Object[0];
                            timber.log.Timber.a.v(v4_3).a("无法截图", v1_2);
                            return v9_4;
                        }
                    }
                }
            } else {
                return 0;
            }
        } else {
            if (v9_9 == 1) {
                com.yunke.rpa.business.scripts.aiimg.TextMatchMode v0_2 = v7_0.Z$1;
                v1_1 = v7_0.Z$0;
                v2_1 = ((String) v7_0.L$7);
                v3_1 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v7_0.L$6);
                String v4_1 = ((String) v7_0.L$5);
                v5_0 = ((String) v7_0.L$4);
                String v9_1 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v7_0.L$3);
                v10_1 = ((android.content.Context) v7_0.L$2);
                v11_1 = ((String) v7_0.L$1);
                v12_1 = ((com.yunke.rpa.business.scripts.aiimg.d) v7_0.L$0);
                kotlin.e.b(v6_2);
                v4_2 = v0_2;
                v0_1 = v4_1;
                v6_1 = v9_1;
            } else {
                if (v9_9 == 2) {
                    v0_3 = v7_0.Z$1;
                    v1_1 = v7_0.Z$0;
                    v2_1 = ((String) v7_0.L$7);
                    v3_1 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v7_0.L$6);
                    v4_3 = ((String) v7_0.L$5);
                    v5_0 = ((String) v7_0.L$4);
                    String v9_6 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v7_0.L$3);
                    v10_1 = ((android.content.Context) v7_0.L$2);
                    v13_2 = ((String) v7_0.L$1);
                    v11_2 = ((com.yunke.rpa.business.scripts.aiimg.d) v7_0.L$0);
                    kotlin.e.b(v6_2);
                    v6_1 = v9_6;
                    v9_4 = 0;
                } else {
                    if (v9_9 == 3) {
                        v0_3 = v7_0.Z$1;
                        v1_1 = v7_0.Z$0;
                        v2_3 = ((android.graphics.Bitmap) v7_0.L$7);
                        v3_3 = ((String) v7_0.L$6);
                        v4_5 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v7_0.L$5);
                        v5_3 = ((String) v7_0.L$4);
                        String v9_8 = ((String) v7_0.L$3);
                        com.yunke.rpa.business.scripts.aiimg.d v12_7 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v7_0.L$2);
                        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v13_6 = ((String) v7_0.L$1);
                        String v10_7 = ((com.yunke.rpa.business.scripts.aiimg.d) v7_0.L$0);
                        kotlin.e.b(v6_2);
                        v6_3 = v9_8;
                        v11_4 = v12_7;
                        v12_5 = v13_6;
                        v9_4 = 0;
                        v13_4 = v10_7;
                    } else {
                        if (v9_9 == 4) {
                            com.yunke.rpa.business.scripts.aiimg.TextMatchMode v0_7 = v7_0.Z$1;
                            v1_1 = v7_0.Z$0;
                            v2_3 = ((android.graphics.Bitmap) v7_0.L$7);
                            v3_3 = ((String) v7_0.L$6);
                            v4_5 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v7_0.L$5);
                            v5_3 = ((String) v7_0.L$4);
                            String v9_13 = ((String) v7_0.L$3);
                            v11_4 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v7_0.L$2);
                            v12_5 = ((String) v7_0.L$1);
                            com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v13_10 = ((com.yunke.rpa.business.scripts.aiimg.d) v7_0.L$0);
                            kotlin.e.b(v6_2);
                            v15_0 = 0;
                            v14_4 = v0_7;
                            v0_6 = v8_2;
                            v8_3 = v13_10;
                            v13_8 = v9_13;
                        } else {
                            if (v9_9 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(v6_2);
                                return v6_2;
                            }
                        }
                    }
                }
            }
        }
        return v0_6;
    }
}
