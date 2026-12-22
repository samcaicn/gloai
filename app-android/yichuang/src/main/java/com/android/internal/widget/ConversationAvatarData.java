package com.android.internal.widget;

import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ConversationAvatarData {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static final class OneToOneConversationAvatarData implements ConversationAvatarData {
        public final Drawable mDrawable;

        /* JADX INFO: Access modifiers changed from: package-private */
        public OneToOneConversationAvatarData(Drawable drawable) {
            this.mDrawable = drawable;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static final class GroupConversationAvatarData implements ConversationAvatarData {
        final Drawable mLastIcon;
        final Drawable mSecondLastIcon;

        /* JADX INFO: Access modifiers changed from: package-private */
        public GroupConversationAvatarData(Drawable lastIcon, Drawable secondLastIcon) {
            this.mLastIcon = lastIcon;
            this.mSecondLastIcon = secondLastIcon;
        }
    }
}
