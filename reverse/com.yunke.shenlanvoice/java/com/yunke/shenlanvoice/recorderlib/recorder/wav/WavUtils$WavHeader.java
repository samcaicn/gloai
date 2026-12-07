package com.yunke.shenlanvoice.recorderlib.recorder.wav;
public class WavUtils$WavHeader {
    final short audioFormat;
    short blockAlign;
    int byteRate;
    short channels;
    final String dataChunkId;
    int dataChunkSize;
    final String formatChunkId;
    final int formatChunkSize;
    final String riffChunkId;
    int riffChunkSize;
    final String riffType;
    short sampleBits;
    int sampleRate;

    WavUtils$WavHeader(int p2, int p3, short p4, short p5)
    {
        this.riffChunkId = "RIFF";
        this.riffType = "WAVE";
        this.formatChunkId = "fmt ";
        this.formatChunkSize = 16;
        this.audioFormat = 1;
        this.dataChunkId = "data";
        this.riffChunkSize = p2;
        this.channels = p4;
        this.sampleRate = p3;
        this.byteRate = (((p3 * p5) / 8) * p4);
        this.blockAlign = ((short) ((p4 * p5) / 8));
        this.sampleBits = p5;
        this.dataChunkSize = (p2 - 44);
        return;
    }

    public byte[] getHeader()
    {
        return com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.merger(com.zlw.main.recorderlib.utils.ByteUtils.toBytes("RIFF"), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.riffChunkSize)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes("WAVE")), com.zlw.main.recorderlib.utils.ByteUtils.toBytes("fmt ")), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(16)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(1)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.channels)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.sampleRate)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.byteRate)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.blockAlign)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.sampleBits)), com.zlw.main.recorderlib.utils.ByteUtils.toBytes("data")), com.zlw.main.recorderlib.utils.ByteUtils.toBytes(this.dataChunkSize));
    }
}
