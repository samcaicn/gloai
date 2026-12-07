<script>

        //拨打电话
          function bodadianhua() {
            callApp({
              fnName: 'callPhone',
              params: {
               <!--默认写死-->
                 pushType: 'plancustomCellPhone',
                <!--客户号码-->
                 phone: '13800138000',
                <!--md5加密 当前登陆userid + 时间戳 格式 md5('userid', '时间戳')-->
                callId: '69C1F4B7B6E188F2091470008C5FC5BC'
              },
              callback: (data, resFromApp) => {
                console.log('app 返回数据', data, resFromApp);
              }
            });
          }

             // 添加微信的方法
              function tianjiaweixin() {
                  callApp({
                  fnName: 'addWeChat',
                  params: {
                    <!--要添加的客户姓名-->
                    remark: '客户姓名',
                    <!--要添加的客户号码-->
                     phone: '13800138000',
                    <!--默认设置脱敏-->
                    coverPhone: '1',
                      <!--默认写死 个人微信-->
                     addType: 'geren'
                    },
                  callback: (data, resFromApp) => {
                    console.log('app 返回数据', data, resFromApp);
                  }
                 });
              }

                // 添加微信的方法
              function fasongweixin() {
                 callApp({
                  fnName: 'addWeChat',
                  params: {
                    <!--要添加的客户姓名-->
                    remark: '客户姓名',
                    <!--要添加的客户号码-->
                     phone: '13800138000',
                    <!--默认设置脱敏-->
                    coverPhone: '1',
                    <!--发送微信需要有微信id，会直接跳转微信聊天界面，没有微信id 不传或者为空 会模拟点击进去到聊天界面-->
                    wxid: 'gegerenren',
                      <!--默认写死 个人微信-->
                     addType: 'geren'
                 },
                 callback: (data, resFromApp) => {
                     console.log('app 返回数据', data, resFromApp);
                 }
                });
              }

                  // 发送短信的方法
                  function fasongduanxin() {
                       callApp({
                          fnName: 'sendSms',
                          params: {
                            <!--默认值不允许修改-->
                            pushType: 'phone_sms_send',
                            <!--要发送的客户号码-->
                             phone: '13800138000',
                            <!--短信内容-->
                            sms: '短信内容'
                         },
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                  }

                    // 新建客户js调用保存数据
                  function baocun() {
                       callApp({
                          fnName: 'saveCustomer',
                          params: {},
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                  }
                    //新建客户js调用返回
                     function fanhui() {
                       callApp({
                          fnName: 'backTolist',
                          params: {},
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                  }

                   //客户详情绑定微信跳转
                 //原生界面绑定成功返回 刷新客户详情展示
                  function bangdingweixin() {
                       callApp({
                          fnName: 'tobindWeChat',
                          params: {
                            <!--当前详情的客户号码-->
                             phone: '13800138000',
                            <!--当前详情的客户id-->
                            planId: 'planId'
                         },
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                  }

                    // 客户详情拨打电话的方法
                    function kehubodadianhua() {
                       callApp({
                          fnName: 'callPhone',
                          params: {
                            <!--默认值不允许修改-->
                            pushType: 'plancustomCellPhone',
                            <!--当前详情的客户号码-->
                             phone: '13800138000',
                            <!--md5加密 当前登陆userid + 时间戳 格式 md5('userid', '时间戳')-->
                            callId: '69C1F4B7B6E188F2091470008C5FC5BC'
                         },
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                     }

                    //客户详情写跟进界面调用
                    function kehuxiangqingxiegenjin() {
                       callApp({
                          fnName: 'toGenJin',
                          params: {
                            <!--当前客户详情的客户id-->
                            userid: '客户id',
                         },
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                     }

                    // 现场录音 关联客户返回
                    function xianchangjs() {
                       callApp({
                          fnName: 'bindVoiceId',
                          params: {
                            <!--关联的客户id-->
                            customer_Id: '客户id',
                            <!--关联的客户姓名-->
                            customer_Name: '客户姓名',
                            <!--关联的客户手机号-->
                            customer_Cellphone: '客户手机号',
                            <!--关联的客户备注-->
                            remark: '客户备注',
                         },
                         callback: (data, resFromApp) => {
                             console.log('app 返回数据', data, resFromApp);
                         }
                        });
                     }
        // 调用 Android 方法
        function showToast111() {
<!--        var isPhone = workPhone.getWorkPhone();-->
<!--        alert("是不是工作手机" + isPhone);-->

             // 下面代码测试调用 App 原生功能
            callApp({
              fnName: 'auth',
              params: {
                authorizationCode: 'xxxx'
              },
              callback: (data, resFromApp) => {
                console.log('app 返回数据', data, resFromApp);
              }
            });
        }


/**
 * 调用工作手机原生功能
 * @description
 * 文档：https://docs.qq.com/doc/DRXJWemlVcXFpbHdR?u=e15b4ed3d604434aa7268ec107b5181a@
 * 功能临时放这里，等功能验证后再加到 @caev/utils
 */

let index = 0;

/**
 * 前端处理 App 回调
 * @param {*} callbackName 回调函数名
 * @param {*} resFromApp 从App返回的数据
 * @param {*} callback 处理后的回调函数
 */
function handleAppCallback(callbackName, resFromAppStr, callback) {
  try {
    const resFromApp = JSON.parse(resFromAppStr);
    console.log('app 回调', resFromApp);
    const { data, msg, code } = resFromApp ?? {};
    if (code !== 0) {
      alert(msg || '请稍候再试');
      return;
    }
    if (typeof callback === 'function') {
      // eslint-disable-next-line callback-return
      callback(data, resFromApp);
    }
  } catch (err) {
    console.log('解析回调失败', resFromAppStr);
    console.log('解析回调失败==', err);
  }

  // 调用完成后销毁全局定义的回调函数
  delete window[callbackName];
}

/**
 * 调用云客原生功能
 * @param {object}   options          配置项
 * @param {string}   options.fnName   要调用的云客原生功能名称
 * @param {*}        options.params   要传递的参数
 * @param {function} options.callback 回调函数
 * @example
 * callApp({
 *  fnName: 'auth',
 *  params: {
 *    authorizationCode: 'xxxx'
 *  },
 *  callback: (data, resFromApp) => {
 *    console.log('app 返回数据', data, resFromApp)
 *  }
 * })
 */
function callApp(options = {}) {
  const { fnName, params, callback } = options;
  if (!fnName) {
    throw new Error('fnName is required');
  }
  if (!!callback && typeof callback !== 'function') {
    throw new Error('callback must be a function');
  }

  index += 1;
  const callbackName = `__call_app_${fnName}_${index}__`;
  window[callbackName] = resFromApp => handleAppCallback(callbackName, resFromApp, callback);

  const data = {
    fnName,
    params,
    callbackFn: callbackName,
  };
  window.workPhone.callAppFunction(JSON.stringify(data));
}

// 下面代码测试调用 App 原生功能
<!--callApp({-->
<!--  fnName: 'auth',-->
<!--  params: {-->
<!--    authorizationCode: 'xxxx'-->
<!--  },-->
<!--  callback: (data, resFromApp) => {-->
<!--    console.log('app 返回数据', data, resFromApp);-->
<!--  }-->
<!--});-->



</script>