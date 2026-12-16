package com.bytedance.android.sodecompress.multi;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.callback.LibraryDecompressCallback;
import com.bytedance.android.sodecompress.error.MetadataError;
import com.bytedance.android.sodecompress.exception.CompressedDataBrokenException;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.model.Metadata;
import com.bytedance.android.sodecompress.multi.filewriter.MultiFileSplitWriter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class MultiDecompressor {
    public static final int MSG_DECOMPRESS_ALL_OVER = 2;
    public static final int MSG_DECOMPRESS_BLOCK_OK = 1;
    public static final int MSG_DECOMPRESS_ERROR = 0;
    static final int MSG_DECOMPRESS_FILE_OVER = 3;
    private InternalHandler sHandler;

    public MultiDecompressor(Looper looper, LibraryDecompressCallback libraryDecompressCallback, File file, String str) {
        LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (looper == null) {
            libraryDecompressCallback2.onMetadataDecompressError(new MetadataError(7, "calling thread need call Looper.prepare()"));
        }
        this.sHandler = new InternalHandler(looper, libraryDecompressCallback2, file, str);
    }

    public void decompressAsync(InputStreamProvider inputStreamProvider, Metadata metadata, File file, LibraryDecompressCallback libraryDecompressCallback, String str) {
        LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        MultiFileSplitWriter transformMultiFileSplitWriter = MultiStreamHelper.transformMultiFileSplitWriter(metadata, file, this.sHandler);
        InternalHandler.access$100(this.sHandler, new InternalHandler.OnDecompressCompleteListener(this, transformMultiFileSplitWriter, libraryDecompressCallback2) { // from class: com.bytedance.android.sodecompress.multi.MultiDecompressor.1
            final /* synthetic */ MultiDecompressor this$0;
            final /* synthetic */ LibraryDecompressCallback val$callback;
            final /* synthetic */ MultiFileSplitWriter val$writer;

            {
                LibraryDecompressCallback libraryDecompressCallback3 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback2, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$callback = libraryDecompressCallback3;
            }

            @Override // com.bytedance.android.sodecompress.multi.MultiDecompressor.InternalHandler.OnDecompressCompleteListener
            public void onDecompressComplete() {
                try {
                    this.val$writer.release();
                } catch (IOException e) {
                    this.val$callback.onMetadataDecompressError(new MetadataError(6, "can not close writer rightly!", e));
                }
            }
        });
        try {
            DataBlock transformToMultiStream = MultiStreamHelper.transformToMultiStream(inputStreamProvider, metadata, transformMultiFileSplitWriter);
            this.sHandler.setBlockCount(getBlockCount(transformToMultiStream));
            while (transformToMultiStream != null) {
                XzAsyncThreadPool.execute(transformToMultiStream.getDecompressRunnable(this.sHandler, str));
                transformToMultiStream = transformToMultiStream.next;
            }
        } catch (CompressedDataBrokenException e) {
            libraryDecompressCallback2.onMetadataDecompressError(new MetadataError(4, "compress data broken!", e));
        }
    }

    private int getBlockCount(DataBlock dataBlock) {
        int i = 0;
        while (dataBlock != null) {
            i++;
            dataBlock = dataBlock.next;
        }
        return i;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class InternalHandler extends Handler {
        private static final String TAG = "InternalHandler";
        private int mBlockCount;
        private OnDecompressCompleteListener mCompleteListener;
        private File mDecompressOutDir;
        private LibraryDecompressCallback mLibraryDecompressCallback;
        private String mSupportAbi;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface OnDecompressCompleteListener {
            void onDecompressComplete();
        }

        static /* synthetic */ void access$100(InternalHandler internalHandler, OnDecompressCompleteListener onDecompressCompleteListener) {
            internalHandler.setOnDecompressCompleteListener((OnDecompressCompleteListener) ZeusTransformUtils.wrapperContextForParams(onDecompressCompleteListener, OnDecompressCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private InternalHandler(Looper looper, LibraryDecompressCallback libraryDecompressCallback, File file, String str) {
            super(looper);
            LibraryDecompressCallback libraryDecompressCallback2 = (LibraryDecompressCallback) ZeusTransformUtils.wrapperContextForParams(libraryDecompressCallback, LibraryDecompressCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.mLibraryDecompressCallback = libraryDecompressCallback2;
            this.mDecompressOutDir = file;
            this.mSupportAbi = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBlockCount(int i) {
            this.mBlockCount = i;
            Log.d(TAG, "set block count: " + i);
        }

        private void setOnDecompressCompleteListener(OnDecompressCompleteListener onDecompressCompleteListener) {
            this.mCompleteListener = (OnDecompressCompleteListener) ZeusTransformUtils.wrapperContextForParams(onDecompressCompleteListener, OnDecompressCompleteListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX WARN: Code restructure failed: missing block: B:6:0x0008, code lost:
        
            if (r0 != 2) goto L21;
         */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r6) {
            /*
                r5 = this;
                int r0 = r6.what
                if (r0 == 0) goto L5c
                r1 = 1
                if (r0 == r1) goto Lb
                r1 = 2
                if (r0 == r1) goto L1a
                goto L6d
            Lb:
                int r0 = r5.mBlockCount
                int r0 = r0 - r1
                r5.mBlockCount = r0
                if (r0 <= 0) goto L13
                goto L6d
            L13:
                java.lang.String r0 = "InternalHandler"
                java.lang.String r1 = "All block decompress!Pass through."
                com.bytedance.android.sodecompress.log.Log.d(r0, r1)
            L1a:
                com.bytedance.android.sodecompress.multi.MultiDecompressor$InternalHandler$OnDecompressCompleteListener r0 = r5.mCompleteListener
                if (r0 == 0) goto L21
                r0.onDecompressComplete()
            L21:
                java.io.File r0 = r5.mDecompressOutDir
                if (r0 != 0) goto L3a
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "Decompress output dir should not be null!"
                r0.<init>(r1)
                com.bytedance.android.sodecompress.callback.LibraryDecompressCallback r1 = r5.mLibraryDecompressCallback
                com.bytedance.android.sodecompress.error.MetadataError r2 = new com.bytedance.android.sodecompress.error.MetadataError
                r3 = 6
                java.lang.String r4 = "Decompress output dir is null!"
                r2.<init>(r3, r4, r0)
                r1.onMetadataDecompressError(r2)
                goto L6d
            L3a:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.io.File r1 = r5.mDecompressOutDir
                java.lang.String r1 = r1.getPath()
                r0.append(r1)
                java.lang.String r1 = "/"
                r0.append(r1)
                java.lang.String r1 = r5.mSupportAbi
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                com.bytedance.android.sodecompress.callback.LibraryDecompressCallback r1 = r5.mLibraryDecompressCallback
                r1.onMetadataDecompressComplete(r0)
                goto L6d
            L5c:
                com.bytedance.android.sodecompress.callback.LibraryDecompressCallback r0 = r5.mLibraryDecompressCallback
                java.lang.Object r1 = r6.obj
                java.lang.Class<com.bytedance.android.sodecompress.error.MetadataError> r2 = com.bytedance.android.sodecompress.error.MetadataError.class
                java.lang.String r3 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
                com.bytedance.android.sodecompress.error.MetadataError r1 = (com.bytedance.android.sodecompress.error.MetadataError) r1
                r0.onMetadataDecompressError(r1)
            L6d:
                super.handleMessage(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sodecompress.multi.MultiDecompressor.InternalHandler.handleMessage(android.os.Message):void");
        }
    }
}
