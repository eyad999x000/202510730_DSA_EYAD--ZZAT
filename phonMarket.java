public class phone {

    private String color;
    private int model;
    private char type;

    public String getcolor(){
        return color;
    }
    public void setcolor(String color){ 
        this.color=color;
    }
     public int getmodel(){
        return model;  
    }
    public void setage(int model){
        this.model=model;
    }
     public char gettype(){
        return type;
    }
    public void settype(char type){
        this.type=type;
    }

    String ToString(){
        return "color"+color+",model"+model+",type"+type;
    }
    
}
