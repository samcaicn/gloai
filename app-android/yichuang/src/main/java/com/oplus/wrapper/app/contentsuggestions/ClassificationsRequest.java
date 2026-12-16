package com.oplus.wrapper.app.contentsuggestions;

import android.app.contentsuggestions.ClassificationsRequest;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class ClassificationsRequest {
    private final android.app.contentsuggestions.ClassificationsRequest mClassificationsRequest;

    private ClassificationsRequest(android.app.contentsuggestions.ClassificationsRequest classificationsRequest) {
        this.mClassificationsRequest = classificationsRequest;
    }

    public List<ContentSelection> getSelections() {
        List<android.app.contentsuggestions.ContentSelection> selections = this.mClassificationsRequest.getSelections();
        final List<ContentSelection> oplusSelections = new ArrayList<>(selections.size());
        selections.forEach(new Consumer() { // from class: com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                oplusSelections.add(new ContentSelection((android.app.contentsuggestions.ContentSelection) obj));
            }
        });
        return oplusSelections;
    }

    public Bundle getExtras() {
        return this.mClassificationsRequest.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public android.app.contentsuggestions.ClassificationsRequest getClassificationsRequest() {
        return this.mClassificationsRequest;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final ClassificationsRequest.Builder mBuilder;

        public Builder(List<ContentSelection> selections) {
            final List<android.app.contentsuggestions.ContentSelection> androidSelections = new ArrayList<>(selections.size());
            selections.forEach(new Consumer() { // from class: com.oplus.wrapper.app.contentsuggestions.ClassificationsRequest$Builder$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    androidSelections.add(((ContentSelection) obj).getContentSelection());
                }
            });
            this.mBuilder = new ClassificationsRequest.Builder(androidSelections);
        }

        public Builder setExtras(Bundle extras) {
            this.mBuilder.setExtras(extras);
            return this;
        }

        public ClassificationsRequest build() {
            return new ClassificationsRequest(this.mBuilder.build());
        }
    }
}
