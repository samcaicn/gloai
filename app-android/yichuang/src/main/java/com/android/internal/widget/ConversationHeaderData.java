package com.android.internal.widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public final class ConversationHeaderData {
    private final ConversationAvatarData mConversationAvatarData;
    private final CharSequence mConversationText;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConversationHeaderData(CharSequence conversationText, ConversationAvatarData conversationAvatarData) {
        this.mConversationText = conversationText;
        this.mConversationAvatarData = conversationAvatarData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence getConversationText() {
        return this.mConversationText;
    }

    public ConversationAvatarData getConversationAvatar() {
        return this.mConversationAvatarData;
    }
}
