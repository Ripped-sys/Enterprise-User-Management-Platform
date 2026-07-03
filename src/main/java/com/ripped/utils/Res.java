package com.ripped.utils;
import java.util.Objects;
public class Res {
    private Integer code;
    private String msg;
    private Object date;
    public Res(){
    }
    @Override
    public String toString(){
        return "Res{"+
                "code="+code +
                ",msg='"+ msg +'\''+
                ",date="+ date +
                '}';
    }
    @Override
    public boolean equals(Object O){
        if (this ==O )return true;
        if (O==null || getClass() !=O.getClass() )return false;
        Res res = (Res) O;
        return Objects .equals(code,res.code)&&
                Objects .equals(msg,res.msg)&&
                Objects .equals(date,res.date);
    }
    @Override
    public int hashCode(){
        return Objects.hash(code,msg,date);
    }

    public Integer getCode() {
        return code;
    }
    public void setCode(Integer code){
        this.code =code;
    }
    public String getMsg (){
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getDate() {
        return date;
    }
    public void setDate(Object date){
        this.date=date;
    }

    public Res (Integer code,String msg, Object date) {
        this.code=code;
        this.msg =msg;
        this.date=date;
    }
}
