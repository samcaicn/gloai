import base64

src = '/Volumes/d/ai/zhibo/mobile/web/hotupdate/public/voice-icons/va_default.png'
dst = '/Volumes/d/ai/zhibo/mobile/web/hotupdate/voice-icon.js'
data = open(src, 'rb').read()
b64 = base64.b64encode(data).decode()
with open(dst, 'w') as f:
    f.write('// Built-in default voice-role icon (PNG, base64). Served by the Worker.\n')
    f.write('export const VOICE_ICON_PNG_BASE64 =\n')
    f.write("  '" + b64 + "';\n")
print('written', dst, len(b64))
