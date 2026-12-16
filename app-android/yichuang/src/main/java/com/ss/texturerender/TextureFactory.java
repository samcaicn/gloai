package com.ss.texturerender;

import android.opengl.GLES20;
import android.util.Log;
import com.ss.texturerender.Texture;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TextureFactory implements Texture.OnTextureReturnListener {
    private static final String TAG = "TextureFactory";
    private ArrayList<ITexture> mTextures = new ArrayList<>();

    @Override // com.ss.texturerender.Texture.OnTextureReturnListener
    public void onTextureReturn(ITexture iTexture) {
        ITexture iTexture2 = (ITexture) ZeusTransformUtils.wrapperContextForParams(iTexture, ITexture.class, "com.byted.broadcast.lite");
        synchronized (this.mTextures) {
            this.mTextures.add(iTexture2);
            Log.d(TAG, "add texture = " + iTexture2 + "size = " + this.mTextures.size());
        }
    }

    private static int loadTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        if (iArr[0] == 0) {
            throw new RuntimeException("Error gen texture.");
        }
        if (iArr[0] != 0) {
            GLES20.glBindTexture(i, iArr[0]);
            GLES20.glTexParameteri(i, 10242, 33071);
            GLES20.glTexParameteri(i, 10243, 33071);
            GLES20.glTexParameteri(i, 10241, 9729);
            GLES20.glTexParameteri(i, 10240, 9729);
        }
        return iArr[0];
    }

    public ITexture createTexture(int i) {
        ITexture iTexture;
        synchronized (this.mTextures) {
            if (this.mTextures.size() > 0) {
                Iterator<ITexture> it = this.mTextures.iterator();
                while (it.hasNext()) {
                    iTexture = (ITexture) ZeusTransformUtils.preCheckCast(it.next(), ITexture.class, "com.byted.broadcast.lite");
                    if (iTexture.getTexTarget() == i) {
                        it.remove();
                        Log.d(TAG, "reuse texture:" + iTexture + " texTarget:" + iTexture.getTexTarget());
                        break;
                    }
                }
            }
            iTexture = null;
            if (iTexture == null) {
                int loadTexture = loadTexture(i);
                iTexture = new Texture(loadTexture, i, this);
                Log.i(TAG, "new Texture = " + iTexture + "id = " + loadTexture);
            }
        }
        iTexture.addRef();
        return iTexture;
    }

    public void release() {
        synchronized (this.mTextures) {
            Iterator<ITexture> it = this.mTextures.iterator();
            while (it.hasNext()) {
                ((Texture) ZeusTransformUtils.preCheckCast(it.next(), Texture.class, "com.byted.broadcast.lite")).release();
                it.remove();
            }
        }
    }
}
