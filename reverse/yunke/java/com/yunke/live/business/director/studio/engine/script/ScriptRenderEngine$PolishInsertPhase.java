package com.yunke.live.business.director.studio.engine.script;
final enum class ScriptRenderEngine$PolishInsertPhase extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase[] $VALUES;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase NORMAL;
    public static final enum com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase POLISHED_SEGMENTS;

    private static final synthetic com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase[] $values()
    {
        return new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase[] {com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.NORMAL, com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.POLISHED_SEGMENTS});
    }

    static ScriptRenderEngine$PolishInsertPhase()
    {
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.NORMAL = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase("NORMAL", 0);
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.POLISHED_SEGMENTS = new com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase("POLISHED_SEGMENTS", 1);
        kotlin.enums.a v0_1 = com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.$values();
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.$VALUES = v0_1;
        com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.$ENTRIES = kotlin.enums.b.a(v0_1);
        return;
    }

    private ScriptRenderEngine$PolishInsertPhase(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.$ENTRIES;
    }

    public static com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase valueOf(String p1)
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase) Enum.valueOf(com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase, p1));
    }

    public static com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase[] values()
    {
        return ((com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase[]) com.yunke.live.business.director.studio.engine.script.ScriptRenderEngine$PolishInsertPhase.$VALUES.clone());
    }
}
