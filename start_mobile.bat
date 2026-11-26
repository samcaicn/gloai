@echo off
chcp 65001 >nul
cd /d "%~dp0web"
title tuptup 端侧话术助手 - 本地预览服务
echo ============================================
echo  tuptup 端侧话术助手
echo  本地预览: http://localhost:8020
echo  手机访问: http://本机局域网IP:8020
echo  说明: 本应用纯前端运行, 此服务仅用于托管静态文件
echo ============================================
echo.
where npx >nul 2>nul
if %errorlevel%==0 (
  npx serve . -l 8020
) else (
  echo 未找到 Node/npx, 请用 Python 启动:
  echo   python -m http.server 8020
  "D:\Program Files (x86)\python\python.exe" -m http.server 8020
)
pause
