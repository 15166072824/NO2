<template>
	<div>
		<div class="login_view">
			<div class="outTitle_view">
				<div class="outTilte">账号找回</div>
			</div>
			<el-form :model="findForm" class="login_form">
				<div class="list_item">
					<div class="list_label">
						手机号：
					</div>
					<input class="list_inp" v-model="findForm.shouji" placeholder="请输入账号绑定的手机号" />
				</div>
				<div class="list_item">
					<div class="list_label">
						验证码：
					</div>
					<input class="list_inp" v-model="findForm.verifyCode" placeholder="请输入验证码" />
					<el-button class="list_btn" @click="sendCode" :disabled="countdown > 0">{{ countdown > 0 ? countdown + 's后重新获取' : '获取验证码' }}</el-button>
				</div>
				<div class="btn_view">
					<el-button class="login" type="success" @click="findBack">找回账号</el-button>
					<el-button class="register" @click="goBack">返回登录</el-button>
				</div>
			</el-form>
		</div>
	</div>
</template>
<script setup>
	import { ref, getCurrentInstance } from "vue";
	const findForm = ref({
		shouji: '',
		verifyCode: ''
	})
	const countdown = ref(0)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	
	const sendCode = async () => {
		if (!findForm.value.shouji) {
			context?.$toolUtil.message('请输入手机号', 'error')
			return;
		}
		try {
			const res = await context?.$http.post('/yonghu/sendVerifyCode', { shouji: findForm.value.shouji })
			if (res.data.code === 0) {
				context?.$toolUtil.message('验证码已发送', 'success')
				// 开始倒计时
				countdown.value = 60
				const timer = setInterval(() => {
					countdown.value--
					if (countdown.value <= 0) {
						clearInterval(timer)
					}
				}, 1000)
			} else {
				context?.$toolUtil.message(res.data.msg || '发送失败', 'error')
			}
		} catch (error) {
			context?.$toolUtil.message('发送失败', 'error')
		}
	}
	
	const findBack = async () => {
		if (!findForm.value.shouji) {
			context?.$toolUtil.message('请输入手机号', 'error')
			return;
		}
		if (!findForm.value.verifyCode) {
			context?.$toolUtil.message('请输入验证码', 'error')
			return;
		}
		try {
			const res = await context?.$http.post('/yonghu/findBackAccount', { 
				shouji: findForm.value.shouji, 
				verifyCode: findForm.value.verifyCode 
			})
			if (res.data.code === 0) {
				context?.$toolUtil.message('账号找回成功，请登录', 'success')
				context?.$router.push('/login')
			} else {
				context?.$toolUtil.message(res.data.msg || '找回失败', 'error')
			}
		} catch (error) {
			context?.$toolUtil.message('找回失败', 'error')
		}
	}
	
	const goBack = () => {
		context?.$router.push('/login')
	}
</script>

<style lang="scss" scoped>
	.login_view {
        background-image: url("http://clfile.zggen.cn/20250118/2e4ceeeee8254e16adf5ec27bff6ed95.jpg")!important;
		// 标题盒子
		.outTitle_view {
			.outTilte {
			}
		}
		// 表单盒子
		.login_form {
		}
		// item盒子
		.list_item {
			// label
			.list_label {
			}
			// 输入框
			.list_inp {
			}
			// 按钮
			.list_btn {
				margin-left: 10px;
			}
		}
		// 按钮盒子
		.btn_view {
			// 登录
			.login {
			}
			// 注册
			.register {
			}
		}
	}

</style>
<style>

.login_view {
    min-height: 100vh;
    position: relative;
    background: url(http://clfile.zggen.cn/20250118/2e4ceeeee8254e16adf5ec27bff6ed95.jpg) no-repeat center center / cover;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
}

.login_view .login_form{
    width: 600px;
    margin: 20px 40% 40px 0;
    padding: 30px 60px 30px 20px;
    display: flex;
    flex-wrap: wrap;
    justify-content: center;
    border-radius: 10px;
    background: #fff;
    border:10px solid #ddd;
}

.login_view .outTitle_view{
    display: flex;
    align-items: center;
    padding: 0px 0px 10px;
    margin: 0 40% 0 0;
}
.login_view .outTitle_view .outTilte{
    color: #333;
    font-size: 26px;
    font-weight: 600;
}

.login_view .login_form .list_item{
    display: flex;
    align-items: center;
    width: 100%;
    justify-content: center;
    margin: 0px 10px 20px 0px;
}
.login_view .login_form .list_item .list_label{
    width: 120px;
    text-align: right;
    font-size: 16px;
}
.login_view .login_form .list_item .list_inp{
    height: 36px;
    line-height: 36px;
    border:none;
    border-bottom: 1px solid rgb(221, 221, 221);
    padding: 0px 10px;
    width: calc(100% - 220px);
    font-size: 16px;
}
.login_view .login_form .list_item .list_btn{
    width: 100px;
    margin-left: 10px;
}

.login_view .login_form .btn_view{
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    padding: 0px 0px 0px 120px;
    width: 100%;
}
.login_view .login_form .btn_view .login{
    margin: 0px 20px 12px 0px;
    padding: 0px 10px;
    width: auto;
    height: 34px;
    font-size: 16px;
    color: rgb(255, 255, 255);
    border-radius: 0px;
    border: 0px;
    background: var(--theme);
    cursor: pointer;
    min-width:80px;
}
.login_view .login_form .btn_view .register{
    margin: 0px 20px 12px 0px;
    padding: 0px;
    width: auto;
    height: 34px;
    font-size: 16px;
    color: #333;
    border-radius: 4px;
    border: 0px;
    background: none;
    cursor: pointer;
}
.login_view .login_form .btn_view .register:hover{
    color: var(--theme);
}

</style>