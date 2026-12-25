const base = {
    get() {
                return {
            url : "http://localhost:8080/springbooti8s88/",
            name: "springbooti8s88",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbooti8s88/front/index.html'
        };
            },
    getProjectName(){
        return {
            projectName: "高校实验室管理系统"
        }
    }
}
export default base
