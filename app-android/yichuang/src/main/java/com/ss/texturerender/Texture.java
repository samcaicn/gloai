package com.ss.texturerender;

import android.opengl.GLES20;
import android.util.AndroidRuntimeException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class Texture implements ITexture {
    private static final String TAG = "ITexture";
    private ReentrantLock mLock;
    private IRef mRef;
    private int mTexTarget;
    private int mTextureId;
    private OnTextureReturnListener mTextureReturnListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface OnTextureReturnListener {
        void onTextureReturn(ITexture iTexture);
    }

    public void release() {
        TextureRenderLog.d(TAG, this + "release = " + this.mTextureId);
        lock();
        GLES20.glDeleteTextures(1, new int[this.mTextureId], 0);
        unlock();
        TextureRenderLog.d(TAG, this + "release end = " + this.mTextureId);
    }

    public Texture(int i, int i2, OnTextureReturnListener onTextureReturnListener) {
        OnTextureReturnListener onTextureReturnListener2 = (OnTextureReturnListener) ZeusTransformUtils.wrapperContextForParams(onTextureReturnListener, OnTextureReturnListener.class, "com.byted.broadcast.lite");
        TextureRenderLog.d(TAG, "new texture = " + i);
        this.mTextureId = i;
        this.mTextureReturnListener = onTextureReturnListener2;
        this.mRef = new Ref();
        this.mLock = new ReentrantLock();
        this.mTexTarget = i2;
    }

    @Override // com.ss.texturerender.ITexture
    public int getTexTarget() {
        return this.mTexTarget;
    }

    @Override // com.ss.texturerender.ITexture
    public int lock() {
        if (this.mLock.isHeldByCurrentThread()) {
            throw new AndroidRuntimeException("Dead lock!!");
        }
        this.mLock.lock();
        return this.mTextureId;
    }

    @Override // com.ss.texturerender.ITexture
    public int tryLock(int i) {
        try {
            if (this.mLock.tryLock(i, TimeUnit.MILLISECONDS)) {
                return this.mTextureId;
            }
            return -1;
        } catch (InterruptedException unused) {
            return -1;
        }
    }

    @Override // com.ss.texturerender.ITexture
    public void unlock() {
        this.mLock.unlock();
    }

    @Override // com.ss.texturerender.IRef
    public int addRef() {
        int addRef = this.mRef.addRef();
        TextureRenderLog.d(TAG, this + " add ref " + addRef);
        return addRef;
    }

    @Override // com.ss.texturerender.IRef
    public int decRef() {
        int decRef = this.mRef.decRef();
        TextureRenderLog.d(TAG, this + " dec ref " + decRef);
        if (decRef == 1) {
            this.mTextureReturnListener.onTextureReturn(this);
            return 0;
        }
        if (decRef >= 1) {
            return 0;
        }
        throw new RuntimeException(new Exception("reference idx " + (decRef - 1) + " app abort!!"));
    }

    @Override // com.ss.texturerender.IRef
    public int refCnt() {
        return this.mRef.refCnt();
    }
}
