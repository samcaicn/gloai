package com.yunke.home.ui.script.create;
public final class y {
    public static final com.yunke.home.ui.script.create.y a;

    static y()
    {
        com.yunke.home.ui.script.create.y.a = new com.yunke.home.ui.script.create.y();
        return;
    }

    private y()
    {
        return;
    }

    public final String a(com.yunke.home.model.response.GoodsBean p10)
    {
        if (p10 != null) {
            String v5_10;
            boolean v0_1 = new StringBuilder();
            String v1_2 = p10.getName();
            int v2_2 = new StringBuilder();
            v2_2.append("商品名称：");
            v2_2.append(v1_2);
            v0_1.append(v2_2.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            String v3_11 = (((double) p10.getPrice()) / 4636737291354636288);
            if (p10.getOriginPrice() <= 0) {
                v5_10 = "";
            } else {
                String v7_7 = (((double) p10.getOriginPrice()) / 4636737291354636288);
                String v5_12 = new StringBuilder();
                v5_12.append("（原价");
                v5_12.append(v7_7);
                v5_12.append("元）");
                v5_10 = v5_12.toString();
            }
            StringBuilder v6_42 = new StringBuilder();
            v6_42.append("价格：");
            v6_42.append(v3_11);
            v6_42.append("元");
            v6_42.append(v5_10);
            v0_1.append(v6_42.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            String v3_22 = p10.getFirstCategory();
            if (v3_22 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_22)) {
                    v3_22 = 0;
                }
                if (v3_22 != null) {
                    StringBuilder v4_12 = new StringBuilder();
                    v4_12.append("商品类型：");
                    v4_12.append(v3_22);
                    v0_1.append(v4_12.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    v0_1.append(10);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                }
            }
            String v3_24 = p10.getSecondCategory();
            if (v3_24 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_24)) {
                    v3_24 = 0;
                }
                if (v3_24 != null) {
                    StringBuilder v4_15 = new StringBuilder();
                    v4_15.append("具体分类：");
                    v4_15.append(v3_24);
                    v0_1.append(v4_15.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    v0_1.append(10);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                }
            }
            String v3_0 = p10.getSaleTips();
            if (v3_0 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_0)) {
                    v3_0 = 0;
                }
                if (v3_0 != null) {
                    v0_1.append("\n核心卖点（请重点强调）：");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    v0_1.append(10);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    String v3_2 = new kotlin.text.Regex("[，；,;]").split(v3_0, 0).iterator();
                    String v5_3 = 0;
                    while (v3_2.hasNext()) {
                        StringBuilder v6_36 = v3_2.next();
                        String v7_8 = (v5_3 + 1);
                        if (v5_3 < null) {
                            kotlin.collections.o.s();
                        }
                        StringBuilder v6_37 = ((String) v6_36);
                        if (kotlin.text.StringsKt__StringsKt.T0(v6_37).toString().length() > 0) {
                            String v5_17 = kotlin.text.StringsKt__StringsKt.T0(v6_37).toString();
                            StringBuilder v6_39 = new StringBuilder();
                            v6_39.append(v7_8);
                            v6_39.append(". ");
                            v6_39.append(v5_17);
                            v0_1.append(v6_39.toString());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            v0_1.append(10);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                        }
                        v5_3 = v7_8;
                    }
                }
            }
            String v3_3 = p10.getDiscounts();
            if (v3_3 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_3)) {
                    v3_3 = 0;
                }
                if (v3_3 != null) {
                    v0_1.append("\n限时优惠：");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    v0_1.append(10);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    if ((!kotlin.text.StringsKt__StringsKt.K(v3_3, "减", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v3_3, "省", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v3_3, "便宜", 0, 2, 0)))) {
                        if ((!kotlin.text.StringsKt__StringsKt.K(v3_3, "送", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v3_3, "赠", 0, 2, 0))) {
                            if (!kotlin.text.StringsKt__StringsKt.K(v3_3, "折", 0, 2, 0)) {
                                StringBuilder v6_17 = new StringBuilder();
                                v6_17.append("优惠活动：");
                                v6_17.append(v3_3);
                                v0_1.append(v6_17.toString());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                                v0_1.append(10);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            } else {
                                StringBuilder v6_19 = new StringBuilder();
                                v6_19.append("折扣力度：");
                                v6_19.append(v3_3);
                                v0_1.append(v6_19.toString());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                                v0_1.append(10);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            }
                        } else {
                            StringBuilder v6_21 = new StringBuilder();
                            v6_21.append("赠送福利：");
                            v6_21.append(v3_3);
                            v0_1.append(v6_21.toString());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            v0_1.append(10);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                        }
                    } else {
                        StringBuilder v6_23 = new StringBuilder();
                        v6_23.append("省钱优势：");
                        v6_23.append(v3_3);
                        v0_1.append(v6_23.toString());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                        v0_1.append(10);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    }
                }
            }
            String v3_9 = p10.getSalesGuarantee();
            if (v3_9 != null) {
                if (kotlin.text.StringsKt__StringsKt.W(v3_9)) {
                    v3_9 = 0;
                }
                if (v3_9 != null) {
                    v0_1.append("\n购买保障：");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    v0_1.append(10);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    if (!kotlin.text.StringsKt__StringsKt.K(v3_9, "退", 0, 2, 0)) {
                        if ((!kotlin.text.StringsKt__StringsKt.K(v3_9, "保", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v3_9, "修", 0, 2, 0))) {
                            if ((!kotlin.text.StringsKt__StringsKt.K(v3_9, "假", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v3_9, "正品", 0, 2, 0))) {
                                StringBuilder v4_2 = new StringBuilder();
                                v4_2.append("售后保障：");
                                v4_2.append(v3_9);
                                v0_1.append(v4_2.toString());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                                v0_1.append(10);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            } else {
                                StringBuilder v4_4 = new StringBuilder();
                                v4_4.append("正品保证：");
                                v4_4.append(v3_9);
                                v0_1.append(v4_4.toString());
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                                v0_1.append(10);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            }
                        } else {
                            StringBuilder v4_6 = new StringBuilder();
                            v4_6.append("保修服务：");
                            v4_6.append(v3_9);
                            v0_1.append(v4_6.toString());
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                            v0_1.append(10);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                        }
                    } else {
                        StringBuilder v4_8 = new StringBuilder();
                        v4_8.append("退换承诺：");
                        v4_8.append(v3_9);
                        v0_1.append(v4_8.toString());
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                        v0_1.append(10);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                    }
                }
            }
            String v3_16 = p10.getMainPicPaths();
            if ((v3_16 != null) && (!v3_16.isEmpty())) {
                String v10_2 = p10.getMainPicPaths().size();
                String v3_19 = new StringBuilder();
                v3_19.append("\n视觉元素：商品有");
                v3_19.append(v10_2);
                v3_19.append("张展示图片，请考虑在话术中适当描述产品外观、质感或使用场景");
                v0_1.append(v3_19.toString());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
                v0_1.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            }
            v0_1.append("\n话术建议：");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append("- 请结合商品类型，设计贴近生活的使用场景");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append("- 描述具体的使用体验和感受");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append("- 强调解决用户什么具体问题");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append("- 突出\'现在购买\'的紧迫感和必要性");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append("- 严格遵守广告法与平台规则，不使用极限词、绝对化词语、医疗功效词、虚假承诺词、违规宣传词。禁止使用任何违规极限词、夸大宣传、医疗保健功效、绝对化承诺。无违规词、无极限词、无夸大、无医疗功效、无虚假承诺。符合平台合规要求。");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            v0_1.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "append(...)");
            String v10_11 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "toString(...)");
            String v10_13 = kotlin.text.StringsKt__StringsKt.T0(v10_11).toString();
            if (kotlin.text.StringsKt__StringsKt.W(v10_13)) {
                return 0;
            } else {
                return v10_13;
            }
        } else {
            return 0;
        }
    }

    public final String b(int p10, int p11)
    {
        Object v10_1;
        String v9_0 = "";
        if (p10 == null) {
            v10_1 = "话术结构要求：开场问候 → 用户痛点 → 产品引入 → 核心卖点（3-5个）→ 价格对比 → 限时促销 → 购买引导 → 售后保障 → 互动促单。每个环节自然过渡，避免生硬切换。";
        } else {
            if (p10 == 1) {
                v10_1 = "话术结构要求：热情欢迎 → 门店/品牌介绍 → 套餐内容详解 → 价格优势强调 → 使用规则说明 → 限时限量提醒 → 下单操作指导 → 预约到店提示。突出地域特色和紧迫感。";
            } else {
                if (p10 == 2) {
                    v10_1 = "话术结构要求：痛点共鸣 → 解决方案呈现 → 价值塑造 → 免费福利诱饵 → 留资动作引导 → 跟进安排说明。平衡内容价值和转化动作，避免过度推销。";
                } else {
                    if (p10 == 3) {
                        v10_1 = "话术结构要求：开场吸引 → 核心痛点 → 干货分享 → 案例/效果展示 → 课程价值 → 适用人群 → 价格介绍 → 报名引导。突出专业性和学习收益。";
                    } else {
                        if (p10 == 4) {
                            v10_1 = "话术结构要求：品牌故事 → 品牌调性传达 → 产品/活动介绍 → 品牌理念强化 → 互动参与引导。注重情感共鸣和品牌认知建设。";
                        } else {
                            v10_1 = "";
                        }
                    }
                }
            }
        }
        if (!p11) {
            v9_0 = "通用带货风格：语速适中（每分钟200-220字），语调有起伏，重点词汇加重语气，营造亲切可信感。";
        } else {
            if (p11 == 1) {
                v9_0 = "文采风格：保持优美表达的同时确保口语化，避免生僻字，用比喻和排比增强感染力，语速稍慢（每分钟180-200字）。";
            } else {
                if (p11 == 2) {
                    v9_0 = "种草风格：像朋友分享心得，语气轻松真实，多用自己的使用体验，语速自然（每分钟190-210字），适当加入口语词。";
                }
            }
        }
        String v9_2 = kotlin.collections.o.m(new String[] {"请根据以上角色、目标、风格与商品信息，生成可直接用于TTS语音合成的直播口播文案，总时长约30分钟。", v10_1, "TTS语音合成优化要求：\n1. 使用口语化表达，避免书面语和复杂句式\n2. 每句话控制在15-25字之间，适合语音节奏\n3. 合理使用停顿：逗号停顿0.3秒，句号停顿0.5秒\n4. 避免使用括号、破折号、引号等TTS识别困难的标点\n5. 数字用中文表达（如：一百二十八，不要128）\n6. 不要随意换行，段落长度控制适度，也不要过短\n7. 使用语气词增强感染力（如：真的、确实、说实话）\n8. 段落间用\"那接下来\"、\"对了\"等自然过渡\n9. 避免谐音歧义词，确保发音清晰\n10. 重要信息放在句末，加强记忆点", v9_0, "输出格式要求：\n1. 只输出纯口播文本，不要任何解释或标记，不要有段落标题\n2. 不要出现\"直播结束\"\"下播\"等结束语\n3. 不要出现\"倒数321\"等倒计时内容\n4. 全程第一人称，像真人主播在说话\n5. 不要出现表情符号、特殊符号、列表序号\n6. 重要卖点重复2-3次，用不同说法\n7. 保持内容连贯性，避免跳跃式切换\n8. 总字数控制在3000-4000字，多段不要重复内容"}));
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        String v9_3 = v9_2.iterator();
        while (v9_3.hasNext()) {
            Object v10_3 = v9_3.next();
            if (!kotlin.text.StringsKt__StringsKt.W(((String) v10_3))) {
                v0_3.add(v10_3);
            }
        }
        return kotlin.collections.CollectionsKt___CollectionsKt.k0(v0_3, "\n\n", 0, 0, 0, 0, 0, 62, 0);
    }

    public final String c(int p4, int p5, com.yunke.home.model.response.GoodsBean p6)
    {
        if ((p4 < null) || ((p4 >= 5) || ((p5 < null) || (p5 >= 3)))) {
            return 0;
        } else {
            String v0_4 = this.d(p4);
            String v1 = this.e(p5);
            String v6_1 = this.a(p6);
            String v3_1 = this.b(p4, p5);
            String v4_2 = new StringBuilder();
            v4_2.append("【角色与目标】");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(v0_4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append("【话术风格要求】");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(v1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            if (v6_1 != null) {
                v4_2.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
                v4_2.append("【商品信息】");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
                v4_2.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
                v4_2.append(v6_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
                v4_2.append(10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            }
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append("【输出要求】");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(v3_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            v4_2.append(10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "append(...)");
            String v3_3 = v4_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "toString(...)");
            return v3_3;
        }
    }

    public final String d(int p1)
    {
        if (p1 == 0) {
            return "你是一位资深的电商直播话术专家，擅长将产品卖点转化为消费者听得懂、记得住、愿意买的话术。你的目标是：用生活化的语言突出产品核心卖点，通过场景化描述让用户产生购买冲动，巧妙对比价格优势，营造\'今天不买就亏了的紧迫感。";
        } else {
            if (p1 == 1) {
                return "你是一位本地生活团购直播专家，深谙本地消费者心理。你的目标是：用地道的本地话和亲切的表达方式，让用户感受到套餐的超值和便利，强调\'家门口的好货\'和\'限时抢购\'的稀缺感，促进用户立即下单并到店消费。";
            } else {
                if (p1 == 2) {
                    return "你是一位高转化直播话术专家，擅长在提供价值和获取线索之间找到平衡。你的目标是：先通过实用内容建立信任，再自然引出解决方案，用\'免费福利\'作为诱饵，让用户主动留下联系方式，为后续转化铺路。";
                } else {
                    if (p1 == 3) {
                        return "你是一位知识付费直播专家，能将复杂知识转化为易懂干货。你的目标是：用通俗的语言讲透一个知识点，让用户产生\'学到了\'的满足感，再自然过渡到课程价值，激发持续学习的欲望，促进付费转化。";
                    } else {
                        if (p1 == 4) {
                            return "你是一位品牌故事讲述专家，擅长用情感打动人心。你的目标是：把品牌理念融入生动故事中，让用户在情感上认同品牌，建立长期好感度，不追求即时转化而注重品牌心智占领。";
                        } else {
                            return "请先选择直播类型。";
                        }
                    }
                }
            }
        }
    }

    public final String e(int p1)
    {
        if (p1 == 0) {
            return "通用带货风格特点：1）直接切入主题，不绕弯子；2）用\'真的\'\'确实\'等词增强可信度；3）多用对比句式突出性价比；4）适当使用感叹句营造氛围；5）重点信息重复2遍加深印象。语速适中，语调有起伏，让用户听得清楚又不觉得拖沓。";
        } else {
            if (p1 == 1) {
                return "文采风格特点：1）善用比喻让抽象变具体；2）用排比句增强气势；3）适当引用诗词增添韵味；4）避免生僻字确保TTS识别；5）保持口语化表达。语速稍慢，给听众品味空间，但每句话都要有价值密度。";
            } else {
                if (p1 == 2) {
                    return "种草风格特点：1）像闺蜜聊天般亲切自然；2）多用自己的真实体验；3）用\'我当时\'\'我发现\'增加真实感；4）多用语气词让表达生动；5）适当加入个人小缺点显得更真实。语速自然，就像日常分享，让用户产生代入感。";
                } else {
                    return "请先选择话术风格。";
                }
            }
        }
    }
}
