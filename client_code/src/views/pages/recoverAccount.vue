<template>
	<div class="recover_view">
		<div class="outTitle_view">
			<div class="outTilte">账号找回</div>
		</div>
		<el-form :model="recoverForm" class="recover_form" :rules="rules" ref="recoverFormRef">
			<div class="list_item">
				<div class="list_label">
					账号：
				</div>
				<el-input class="list_inp" v-model="recoverForm.zhanghao" placeholder="请输入账号" />
			</div>
			<div class="list_item">
				<div class="list_label">
					手机号：
				</div>
				<el-input class="list_inp" v-model="recoverForm.shouji" placeholder="请输入手机号" />
			</div>
			<div class="list_item">
				<div class="list_label">
					验证码：
				</div>
				<el-input class="list_inp_code" v-model="recoverForm.code" placeholder="请输入验证码" />
				<el-button class="send_code_btn" @click="sendCode" :disabled="countdown > 0">
					{{ countdown > 0 ? countdown + '秒后重发' : '发送验证码' }}
				</el-button>
			</div>
			<div class="btn_view">
				<el-button class="submit" type="primary" @click="handleRecover">找回账号</el-button>
				<el-button class="back" @click="goBack">返回登录</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		onUnmounted
	} from "vue";
	import {
		useRouter
	} from 'vue-router';
	
	const router = useRouter()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const recoverFormRef = ref(null)
	const countdown = ref(0)
	const timer = ref(null)
	
	const recoverForm = ref({
		zhanghao: '',
		shouji: '',
		code: ''
	})
	
	const rules = ref({
		zhanghao: [{
			required: true,
			message: '请输入账号',
			trigger: 'blur'
		}],
		shouji: [{
			required: true,
			message: '请输入手机号',
			trigger: 'blur'
		}, {
			pattern: /^1[3-9]\d{9}$/,
			message: '请输入正确的手机号',
			trigger: 'blur'
		}],
		code: [{
			required: true,
			message: '请输入验证码',
			trigger: 'blur'
		}]
	})
	
	const sendCode = () => {
		if (!recoverForm.value.shouji) {
			context?.$toolUtil.message('请输入手机号', 'error')
			return
		}
		if (!/^1[3-9]\d{9}$/.test(recoverForm.value.shouji)) {
			context?.$toolUtil.message('请输入正确的手机号', 'error')
			return
		}
		context.$http.post('yonghu/sendVerifyCode', null, {
			params: {
				shouji: recoverForm.value.shouji
			}
		}).then(res => {
			if (res.data.code == 0) {
				context?.$toolUtil.message('验证码：' + res.data.verifyCode, 'success')
				countdown.value = 60
				timer.value = setInterval(() => {
					countdown.value--
					if (countdown.value <= 0) {
						clearInterval(timer.value)
					}
				}, 1000)
			} else {
				context?.$toolUtil.message(res.data.msg, 'error')
			}
		})
	}
	
	const handleRecover = () => {
		recoverFormRef.value.validate((valid) => {
			if (valid) {
				context.$http.post('yonghu/recoverAccount', null, {
					params: {
						zhanghao: recoverForm.value.zhanghao,
						shouji: recoverForm.value.shouji,
						code: recoverForm.value.code
					}
				}).then(res => {
					if (res.data.code == 0) {
						context?.$toolUtil.message(res.data.msg, 'success')
						router.replace('/login')
					} else {
						context?.$toolUtil.message(res.data.msg, 'error')
					}
				})
			}
		})
	}
	
	const goBack = () => {
		router.replace('/login')
	}
	
	onUnmounted(() => {
		if (timer.value) {
			clearInterval(timer.value)
		}
	})
</script>

<style lang="scss" scoped>
	.recover_view {
		min-height: 100vh;
		position: relative;
		background: url(http://clfile.zggen.cn/20250118/2e4ceeeee8254e16adf5ec27bff6ed95.jpg) no-repeat center center / cover;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		
		.outTitle_view {
			display: flex;
			align-items: center;
			padding: 0px 0px 10px;
			margin: 0 40% 0 0;
		}
		
		.outTitle_view .outTilte {
			color: #333;
			font-size: 26px;
			font-weight: 600;
		}
		
		.recover_form {
			width: 600px;
			margin: 20px 40% 40px 0;
			padding: 30px 60px 30px 20px;
			display: flex;
			flex-wrap: wrap;
			justify-content: center;
			border-radius: 10px;
			background: #fff;
			border: 10px solid #ddd;
		}
		
		.list_item {
			display: flex;
			align-items: center;
			width: 100%;
			justify-content: center;
			margin: 0px 10px 20px 0px;
		}
		
		.list_item .list_label {
			width: 120px;
			text-align: right;
			font-size: 16px;
		}
		
		.list_item .list_inp {
			height: 36px;
			line-height: 36px;
			border: none;
			border-bottom: 1px solid rgb(221, 221, 221);
			padding: 0px 10px;
			width: calc(100% - 120px);
			font-size: 16px;
		}
		
		.list_item .list_inp_code {
			height: 36px;
			line-height: 36px;
			border: none;
			border-bottom: 1px solid rgb(221, 221, 221);
			padding: 0px 10px;
			width: calc(100% - 240px);
			font-size: 16px;
		}
		
		.list_item .send_code_btn {
			width: 110px;
			height: 36px;
			margin-left: 10px;
			font-size: 14px;
		}
		
		.btn_view {
			display: flex;
			flex-wrap: wrap;
			align-items: center;
			padding: 0px 0px 0px 120px;
			width: 100%;
		}
		
		.btn_view .submit {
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
			min-width: 80px;
		}
		
		.btn_view .back {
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
		
		.btn_view .back:hover {
			color: var(--theme);
		}
	}
</style>
