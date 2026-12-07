package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$previewVoice$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.ScriptComponent $component;
    final synthetic String $content;
    final synthetic String $speakerId;
    private synthetic Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine this$0;

    public ScriptEngine$previewVoice$1(com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p1, com.yunke.api.studio.model.ScriptComponent p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$component = p2;
        this.$speakerId = p3;
        this.$content = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1 v0_1 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1(this.this$0, this.$component, this.$speakerId, this.$content, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p30)
    {
        boolean v18;
        long v3_0;
        long v2_0;
        kotlin.l v0_13;
        kotlin.l v0_10;
        boolean v11_6;
        kotlinx.coroutines.a2 v9_19;
        long v2_14 = kotlin.coroutines.intrinsics.a.e();
        long v3_10 = this.label;
        try {
            if (v3_10 == 0) {
                kotlin.e.b(p30);
                long v3_4 = ((kotlinx.coroutines.m0) this.L$0).getCoroutineContext().get(kotlinx.coroutines.u1.c0);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
                v3_0 = ((kotlinx.coroutines.u1) v3_4);
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.h(this.this$0);
                kotlinx.coroutines.a2 v9_12 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.b(this.this$0);
                if (v9_12 != null) {
                    kotlinx.coroutines.u1$a.b(v9_12, 0, 1, 0);
                }
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.i(this.this$0, 0);
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 0);
                kotlinx.coroutines.a2 v9_16 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_11 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$1(this.this$0, this.$speakerId, this.$component, 0);
                this.L$0 = v3_0;
                this.label = 1;
                if (kotlinx.coroutines.g.e(v9_16, v10_11, this) != v2_14) {
                    v9_19 = this.$component.getVoiceResourceId();
                    if (v9_19 != null) {
                        if (!kotlin.text.StringsKt__StringsKt.W(v9_19)) {
                            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_14 = this.$component.getVoiceVersion();
                            if (v10_14 == null) {
                                v10_14 = "V1";
                            } else {
                                if (kotlin.text.StringsKt__StringsKt.W(v10_14)) {
                                    v10_14 = 0;
                                } else {
                                }
                                if (v10_14 == null) {
                                } else {
                                }
                            }
                            boolean v11_5 = kotlinx.coroutines.x0.b();
                            com.yunke.tts.TTSConfig v12_5 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$ttsConfig$1(this.this$0, 0);
                            this.L$0 = v3_0;
                            this.L$1 = v9_19;
                            this.L$2 = v10_14;
                            this.label = 2;
                            v11_6 = kotlinx.coroutines.g.e(v11_5, v12_5, this);
                            if (v11_6 != v2_14) {
                                v18 = v10_14;
                                String v17 = v9_19;
                                kotlinx.coroutines.a2 v9_0;
                                boolean v11_0 = ((com.yunke.home.model.response.TtsConfigResponse) v11_6);
                                if (!v11_0) {
                                    v9_0 = 0;
                                } else {
                                    v9_0 = v11_0.getData();
                                }
                                if (v9_0 != null) {
                                    if (!kotlin.text.StringsKt__StringsKt.W(v9_0)) {
                                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_2 = com.yunke.base.data.d.a.i();
                                        if (v10_2 != null) {
                                            if (!kotlin.text.StringsKt__StringsKt.W(v10_2)) {
                                                kotlinx.coroutines.a2 v9_1 = com.yunke.base.utils.b.a(v9_0, v10_2);
                                                if (v9_1 != null) {
                                                    if (!kotlin.text.StringsKt__StringsKt.W(v9_1)) {
                                                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_5 = new org.json.JSONObject(v9_1);
                                                        String v14_0 = v10_5.optString("APP_ID", "");
                                                        String v15_0 = v10_5.optString("ACCESS_TOKEN", "");
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v14_0);
                                                        if (!kotlin.text.StringsKt__StringsKt.W(v14_0)) {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_0);
                                                            if (!kotlin.text.StringsKt__StringsKt.W(v15_0)) {
                                                                android.content.Context v13_0 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.a(this.this$0).requireContext().getApplicationContext();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v13_0);
                                                                com.yunke.tts.TTSConfig.l(v13_0);
                                                                v0_10 = com.yunke.tts.TTSConfig.b(com.yunke.tts.TTSConfig.a, v13_0, v14_0, v15_0, this.$speakerId, v17, v18, this.$component.getSpeechRate(), 0, 0, this.$component.getSentencePauseMs(), this.$component.getParagraphPauseMs(), 0, 2432, 0);
                                                                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.k(this.this$0, v0_10);
                                                                kotlinx.coroutines.a2 v9_9 = kotlinx.coroutines.x0.c();
                                                                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_7 = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2(v0_10, 0);
                                                                this.L$0 = v3_0;
                                                                this.L$1 = v0_10;
                                                                this.L$2 = 0;
                                                                this.label = 3;
                                                                if (kotlinx.coroutines.g.e(v9_9, v10_7, this) != v2_14) {
                                                                    v2_0 = v3_0;
                                                                    kotlinx.coroutines.a2 v9_13 = v0_10;
                                                                    long v3_5 = System.currentTimeMillis();
                                                                    kotlin.l v0_24 = new StringBuilder();
                                                                    v0_24.append("preview_");
                                                                    v0_24.append(v3_5);
                                                                    v9_13.t(v0_24.toString());
                                                                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.f(this.this$0, v9_13);
                                                                    com.yunke.tts.LiveBroadcastTTSManager.v(v9_13, 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$3(this.this$0), new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$4(this.this$0), 3, 0);
                                                                    com.yunke.tts.LiveBroadcastTTSManager.y(v9_13, this.$content, 0, 2, 0);
                                                                    com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 1);
                                                                    if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) == v2_0) {
                                                                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.l(this.this$0, 0);
                                                                    }
                                                                } else {
                                                                    return v2_14;
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                        kotlin.l v0_12 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                                                        if (v0_12 != null) {
                                                            v0_12.u0(0, "TTS凭证无效");
                                                        }
                                                        v0_13 = kotlin.l.a;
                                                        if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) != v3_0) {
                                                            return v0_13;
                                                        } else {
                                                            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.l(this.this$0, 0);
                                                            return v0_13;
                                                        }
                                                    } else {
                                                    }
                                                }
                                                kotlin.l v0_15 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                                                if (v0_15 != null) {
                                                    v0_15.u0(0, "解密TTS配置失败");
                                                }
                                                v0_13 = kotlin.l.a;
                                                if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) != v3_0) {
                                                    return v0_13;
                                                }
                                            } else {
                                            }
                                        }
                                        kotlin.l v0_17 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                                        if (v0_17 != null) {
                                            v0_17.u0(0, "用户未登录");
                                        }
                                        v0_13 = kotlin.l.a;
                                        if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) != v3_0) {
                                            return v0_13;
                                        }
                                    } else {
                                    }
                                }
                                kotlin.l v0_19 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                                if (v0_19 != null) {
                                    v0_19.u0(0, "获取TTS配置失败");
                                }
                                v0_13 = kotlin.l.a;
                                if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) != v3_0) {
                                    return v0_13;
                                }
                            } else {
                                return v2_14;
                            }
                        } else {
                        }
                    }
                    kotlin.l v0_42 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                    if (v0_42 != null) {
                        v0_42.u0(0, "音色资源ID为空");
                    }
                    v0_13 = kotlin.l.a;
                    if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) != v3_0) {
                        return v0_13;
                    }
                } else {
                    return v2_14;
                }
            } else {
                if (v3_10 == 1) {
                    v3_0 = ((kotlinx.coroutines.u1) this.L$0);
                    kotlin.e.b(p30);
                } else {
                    if (v3_10 == 2) {
                        long v3_13 = ((String) this.L$2);
                        v9_19 = ((String) this.L$1);
                        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$previewVoice$1$2 v10_16 = ((kotlinx.coroutines.u1) this.L$0);
                        try {
                            kotlin.e.b(p30);
                            v11_6 = p30;
                            v18 = v3_13;
                            v3_0 = v10_16;
                        } catch (kotlin.l v0_3) {
                            v2_0 = v10_16;
                            throw v0_3;
                        } catch (kotlin.l v0_2) {
                            v2_0 = v10_16;
                            Object[] v5_0 = new Object[0];
                            timber.log.Timber.a.f(v0_2, "Preview voice error", v5_0);
                            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.j(this.this$0, 0);
                            kotlin.l v0_35 = com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.d(this.this$0);
                            if (v0_35 != null) {
                                v0_35.u0(0, "试听出错");
                            }
                            com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.h(this.this$0);
                            if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) == v2_0) {
                            }
                        } catch (kotlin.l v0_1) {
                            v2_0 = v10_16;
                            if (com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.c(this.this$0) == v2_0) {
                                com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine.l(this.this$0, 0);
                            }
                            throw v0_1;
                        }
                    } else {
                        if (v3_10 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_10 = ((com.yunke.tts.LiveBroadcastTTSManager) this.L$1);
                            v2_0 = ((kotlinx.coroutines.u1) this.L$0);
                            kotlin.e.b(p30);
                        }
                    }
                }
            }
        } catch (kotlin.l v0_3) {
            v2_0 = v3_0;
        } catch (kotlin.l v0_2) {
            v2_0 = v3_0;
        } catch (kotlin.l v0_1) {
            v2_0 = v3_0;
        } catch (kotlin.l v0_1) {
        } catch (kotlin.l v0_3) {
        } catch (kotlin.l v0_2) {
        }
        return kotlin.l.a;
    }
}
