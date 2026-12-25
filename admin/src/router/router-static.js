import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import gongyingshang from '@/views/modules/gongyingshang/list'
    import yonghu from '@/views/modules/yonghu/list'
    import shebeidiaobo from '@/views/modules/shebeidiaobo/list'
    import shebeiguihai from '@/views/modules/shebeiguihai/list'
    import shebeiweixiu from '@/views/modules/shebeiweixiu/list'
    import shebeigouzhi from '@/views/modules/shebeigouzhi/list'
    import shebeixujie from '@/views/modules/shebeixujie/list'
    import shebeixinxi from '@/views/modules/shebeixinxi/list'
    import gonggaoxinxi from '@/views/modules/gonggaoxinxi/list'
    import shebeijieyong from '@/views/modules/shebeijieyong/list'
    import shebeituiku from '@/views/modules/shebeituiku/list'
    import shebeifenlei from '@/views/modules/shebeifenlei/list'


//2.配置路由   注意：名字
const routes = [{
    path: '/index',
    name: '首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '首页',
      component: Home,
      meta: {icon:'', title:'center'}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
          ,{
	path: '/gongyingshang',
        name: '供应商',
        component: gongyingshang
      }
          ,{
	path: '/yonghu',
        name: '用户',
        component: yonghu
      }
          ,{
	path: '/shebeidiaobo',
        name: '设备调拨',
        component: shebeidiaobo
      }
          ,{
	path: '/shebeiguihai',
        name: '设备归还',
        component: shebeiguihai
      }
          ,{
	path: '/shebeiweixiu',
        name: '设备维修',
        component: shebeiweixiu
      }
          ,{
	path: '/shebeigouzhi',
        name: '设备购置',
        component: shebeigouzhi
      }
          ,{
	path: '/shebeixujie',
        name: '设备续借',
        component: shebeixujie
      }
          ,{
	path: '/shebeixinxi',
        name: '设备信息',
        component: shebeixinxi
      }
          ,{
	path: '/gonggaoxinxi',
        name: '公告信息',
        component: gonggaoxinxi
      }
          ,{
	path: '/shebeijieyong',
        name: '设备借用',
        component: shebeijieyong
      }
          ,{
	path: '/shebeituiku',
        name: '设备退库',
        component: shebeituiku
      }
          ,{
	path: '/shebeifenlei',
        name: '设备分类',
        component: shebeifenlei
      }
        ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '/',
    name: '首页',
    redirect: '/index'
  }, /*默认跳转路由*/
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})

export default router;
