#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""修复 APK 内双重编码的资产条目名(UTF-8 字节未置 EFS 标志, 被按 cp437 解读成乱码)。

背景: Gradle/zip 工具链对 assets 下非 ASCII 文件名(如 default_sound_effect/1_小哄笑.mp3)
生成的 zip entry 未设置 UTF-8 flag(bit 11), 字节本身是 UTF-8, 但被按 cp437 展示为乱码,
AssetManager.list()/open() 依赖条目名 -> 音效/素材加载失败。原版 APK 该条目 flag=0x800 且名为中文。

做法: 全量重建 zip(原始压缩字节原样搬运, 不改 compress_type/crc/大小),
      对所有 entry 尝试 cp437->utf-8 还原名; 还原成功则改名并置 0x800 标志。
用法: patch_asset_names.py <in.apk> <out.apk>
"""
import struct
import sys


def fix_name(name):
    """cp437 展示名 -> 原始 UTF-8 名; 无法还原则返回 None"""
    if name.isascii():
        return None
    try:
        raw = name.encode('cp437')
        fixed = raw.decode('utf-8')
    except (UnicodeEncodeError, UnicodeDecodeError):
        return None
    if fixed == name or not fixed:
        return None
    return fixed


def main():
    src, dst = sys.argv[1], sys.argv[2]
    with open(src, 'rb') as f:
        data = f.read()

    eocd_off = data.rfind(b'PK\x05\x06')
    if eocd_off < 0:
        raise SystemExit('no EOCD')
    (_sig, _disk, _cd_disk, _n_disk, n_entries, _cd_size, cd_off,
     _clen) = struct.unpack_from('<IHHHHIIH', data, eocd_off)

    entries = []
    off = cd_off
    for _ in range(n_entries):
        if data[off:off + 4] != b'PK\x01\x02':
            raise SystemExit('bad CD sig at %d' % off)
        (csig, ver_made, ver_need, flag, method, mtime, mdate, crc, csize,
         usize, nlen, elen, clen, _ds, iattr, xattr,
         lho) = struct.unpack_from('<IHHHHHHIIIHHHHHII', data, off)
        entries.append(dict(
            flag=flag, method=method, mtime=mtime, mdate=mdate, crc=crc,
            csize=csize, usize=usize, nlen=nlen, elen=elen, clen=clen,
            iattr=iattr, xattr=xattr, lho=lho, cd_off=off,
            name_b=data[off + 46:off + 46 + nlen]))
        off += 46 + nlen + elen + clen

    out = bytearray()
    new_cd = bytearray()
    changed = []
    for e in entries:
        lh = e['lho']
        if data[lh:lh + 4] != b'PK\x03\x04':
            raise SystemExit('bad local sig at %d' % lh)
        (lsig, lver, lflag, lmethod, lmtime, lmdate, lcrc, lcsize, lusize,
         lnlen, lelen) = struct.unpack_from('<IHHHHHIIIHH', data, lh)
        comp_off = lh + 30 + lnlen + lelen
        comp = data[comp_off:comp_off + e['csize']]
        if len(comp) != e['csize']:
            raise SystemExit('truncated entry at %d' % lh)
        # 原 CD 条目的 extra + comment 字节
        cd_extra = data[e['cd_off'] + 46 + e['nlen']:e['cd_off'] + 46
                       + e['nlen'] + e['elen'] + e['clen']]

        new_name = fix_name(e['name_b'].decode('cp437', errors='replace'))
        if new_name is not None:
            nb = new_name.encode('utf-8')
            changed.append((e['name_b'].decode('cp437', 'replace'), new_name))
            lflag |= 0x800
            e['flag'] |= 0x800
            e['name_b'] = nb
            e['nlen'] = len(nb)
        else:
            nb = e['name_b']

        lh_off = len(out)
        out += struct.pack('<IHHHHHIIIHH', 0x04034B50, lver, lflag, lmethod,
                           lmtime, lmdate, lcrc, lcsize, lusize,
                           len(nb), lelen)
        out += nb
        out += data[lh + 30 + lnlen:lh + 30 + lnlen + lelen]
        out += comp

        # external attrs 高 16 位是 Unix mode; 预置 jar 的 dex 带 0444(只读),
        # 原样保留会让 unzip 解出只读文件 -> 后续脚本覆写 dex 时报 Permission denied。
        xattr = e['xattr'] & 0xFFFF
        new_cd += struct.pack('<IHHHHHHIIIHHHHHII', 0x02014B50, 0x031E, 20,
                              e['flag'], e['method'], e['mtime'], e['mdate'],
                              e['crc'], e['csize'], e['usize'], e['nlen'],
                              e['elen'], e['clen'], 0, e['iattr'],
                              xattr, lh_off)
        new_cd += e['name_b'] + cd_extra

    eocd = struct.pack('<IHHHHIIH', 0x06054B50, 0, 0, n_entries, n_entries,
                       len(new_cd), len(out), 0)
    with open(dst, 'wb') as f:
        f.write(out)
        f.write(new_cd)
        f.write(eocd)

    print('patched names: %d' % len(changed))
    for a, b in changed[:10]:
        print('  %s -> %s' % (a, b))


if __name__ == '__main__':
    main()
