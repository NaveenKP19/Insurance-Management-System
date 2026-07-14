function saveToken(token){
        localStorage.setItem( "X-Auth-Token", token );
}


function getToken(){
    return localStorage.getItem( "X-Auth-Token" );
}


function removeToken(){
    localStorage.removeItem( "X-Auth-Token" );
}