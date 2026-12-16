package android.service.controls.templates;

import android.R;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.android.internal.util.Preconditions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class ThumbnailTemplate extends ControlTemplate {
    private static final String KEY_ACTIVE = "key_active";
    private static final String KEY_CONTENT_DESCRIPTION = "key_content_description";
    private static final String KEY_ICON = "key_icon";
    private static final int TYPE = 3;
    private final boolean mActive;
    private final CharSequence mContentDescription;
    private final Icon mThumbnail;

    public ThumbnailTemplate(String templateId, boolean active, Icon thumbnail, CharSequence contentDescription) {
        super(templateId);
        Preconditions.checkNotNull(thumbnail);
        Preconditions.checkNotNull(contentDescription);
        this.mActive = active;
        this.mThumbnail = thumbnail;
        this.mContentDescription = contentDescription;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ThumbnailTemplate(Bundle b) {
        super(b);
        this.mActive = b.getBoolean(KEY_ACTIVE);
        this.mThumbnail = (Icon) b.getParcelable(KEY_ICON, Icon.class);
        this.mContentDescription = b.getCharSequence(KEY_CONTENT_DESCRIPTION, "");
    }

    public boolean isActive() {
        return this.mActive;
    }

    public Icon getThumbnail() {
        return this.mThumbnail;
    }

    public CharSequence getContentDescription() {
        return this.mContentDescription;
    }

    @Override // android.service.controls.templates.ControlTemplate
    public int getTemplateType() {
        return 3;
    }

    @Override // android.service.controls.templates.ControlTemplate
    public void prepareTemplateForBinder(Context context) {
        int width = context.getResources().getDimensionPixelSize(R.dimen.disabled_alpha_device_default);
        int height = context.getResources().getDimensionPixelSize(R.dimen.dialog_title_divider_material);
        rescaleThumbnail(width, height);
    }

    private void rescaleThumbnail(int width, int height) {
        this.mThumbnail.scaleDownIfNecessary(width, height);
    }

    @Override // android.service.controls.templates.ControlTemplate
    Bundle getDataBundle() {
        Bundle b = super.getDataBundle();
        b.putBoolean(KEY_ACTIVE, this.mActive);
        b.putObject(KEY_ICON, this.mThumbnail);
        b.putObject(KEY_CONTENT_DESCRIPTION, this.mContentDescription);
        return b;
    }
}
