package com.yunke.home.ui.timbre;
public final class TimbreAdapter$a extends androidx.recyclerview.widget.DiffUtil$ItemCallback {
    public static final com.yunke.home.ui.timbre.TimbreAdapter$a a;

    static TimbreAdapter$a()
    {
        com.yunke.home.ui.timbre.TimbreAdapter$a.a = new com.yunke.home.ui.timbre.TimbreAdapter$a();
        return;
    }

    private TimbreAdapter$a()
    {
        return;
    }

    public boolean a(com.yunke.api.home.model.SpeakInfo p2, com.yunke.api.home.model.SpeakInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "old");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "new");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getName(), p3.getName())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getState(), p3.getState())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getSpeakId(), p3.getSpeakId())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getSubtitle(), p3.getSubtitle())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getHeadUrl(), p3.getHeadUrl())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getDemoUrl(), p3.getDemoUrl())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getVoiceGender(), p3.getVoiceGender())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getVoiceAge(), p3.getVoiceAge())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p2.getVoiceCategory(), p3.getVoiceCategory())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getVoiceLanguages(), p3.getVoiceLanguages()))))))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public bridge synthetic boolean areContentsTheSame(Object p1, Object p2)
    {
        return this.a(((com.yunke.api.home.model.SpeakInfo) p1), ((com.yunke.api.home.model.SpeakInfo) p2));
    }

    public bridge synthetic boolean areItemsTheSame(Object p1, Object p2)
    {
        return this.b(((com.yunke.api.home.model.SpeakInfo) p1), ((com.yunke.api.home.model.SpeakInfo) p2));
    }

    public boolean b(com.yunke.api.home.model.SpeakInfo p2, com.yunke.api.home.model.SpeakInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "old");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "new");
        if ((p2.getId() != p3.getId()) || (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getSpeakId(), p3.getSpeakId()))) {
            return 0;
        } else {
            return 1;
        }
    }
}
