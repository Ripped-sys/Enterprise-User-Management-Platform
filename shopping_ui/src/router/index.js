import Vue from 'vue'
import Router from 'vue-router'
import login from '../components/login'
import regist from '../components/regist'
import index from '../components/index'
import userList from '../components/userList'
import prodList from '../components/prodList'
import welcome from '../components/welcome'

Vue.use(Router)

export default new Router({
  routes: [
    //默认的登录组件
    {
      path: '/',
      name: 'login',
      component: login
    },
    {
      path: '/regist',
      name: 'regist',
      component: regist
    },
    //主页组件
    {
      path: '/index',
      name: 'index',
      component: index,
      redirect:'/welcome',//重定向到首页
      //子组件
      children:[
        {
          path: '/welcome',
          name: 'welcome',
          component: welcome
        },
        {
          path:'/userList',
          name:'userList',
          component:userList
        },
        {
          path:'/prodList',
          name:'prodList',
          component:prodList
        }
      ]
    },
  ]
})
