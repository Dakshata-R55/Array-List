package ArrayList;

public class List {
    private int size=0;
    int[] listofInt=new int[size];

    public List(){}
    public List(int iniCap){
        this.size=iniCap;
    }

    public void add(int value){
        int[] temArr=new int[0];
        if(size<listofInt.length){
               listofInt[size]=value;
            size++;
        }
        else{
 temArr=new int[size+1];
temArr[size]=value;
for(int i=0;i<size;i++){
temArr[i]=listofInt[i];
}}
size=size+1;
listofInt=temArr;
    }

    public void add(int index,int element){
        int[] temArr=new int[size+1];
        for(int i=0;i<(size+1);i++){
            if(i<index)
            {
                temArr[i]=listofInt[i];
            }
            else if (i==index)
            {
                temArr[i]=element;
            }
            else if(i>index)
            {
                temArr[i]=listofInt[i-1];
            }
        }
        size=size+1;
        listofInt=temArr;
    }


    public void set(int index,int element){
        int[] temArr=new int[size+1];
        for(int i=0;i<=size;i++){
            if(i<index)
            {
                temArr[i]=listofInt[i];
            }
            else if (i==index) {
                temArr[i]=element;
            }else if(i>index){
                temArr[i]=listofInt[i-1];
            }
        }
        size=size+1;
        listofInt=temArr;
    }

public int get(int index) {
    int element=0;
for (int i=0;i<=size;i++){
    if(index==i){
        element=listofInt[i];
    }
}
return element;
}

public int getSize(){
       return size;
}

public boolean isEmpty(){

            if(this.getSize()==0){
                return true;
            }

        return false;
}

public int remove(int index){
    int remove=0;
    int[] temArr=new int[size-1];
    for(int i=0;i<size;i++){
        if(i<index)
        {
            temArr[i]=listofInt[i];
        }
        else if (i==index)
        {
            remove=listofInt[i];
        }
        else if(i>index)
        {
            temArr[i-1]=listofInt[i];
        }
    }
    size=size-1;
    listofInt=temArr;
   return remove;
}

    public boolean removeElement(int element){
        for(int i=0;i<=size;i++){
            if(listofInt[i]==element)
            {
                this.remove(i);
              return true;
            }
        }
        return false;
    }

    public boolean contains(int element)
    {
         for(int i=0;i<=size;i++){
             if(listofInt[i]==element)
             {
                 return true;
             }
         }
         return false;
    }

public int indexOf(int element){
    for(int i=0;i<=size;i++){
        if(listofInt[i]==element)
        {
            return i;
        }
}

return -1;
}

    public int LastIndexOf(int element){
        for(int i=size;i>=0;i--){
            if(listofInt[i]==element)
            {
                return i;
            }
        }
        return -1;
    }

    public void clear(){
        size=0;
        int[] temArr=new int[size];
        this.listofInt=temArr;
    }

    public boolean addAll(List1 list){
        int[] temArr=new int[size+1];

        for(int i=0;i<size;i++){
            if(list.listofInt[i]!=0){
            temArr[i]=listofInt[i];
            temArr[size]=list.listofInt[i];
            return true;
        }}
        size=size+1;
        listofInt=temArr;
        return false;
    }

    public boolean addAll(int index,List1 list){
        int[] temArr=new int[size+1];
        for(int i=0;i<size;i++)
        {
            if(list.listofInt[i]!=0)
            {
                if(i<index)
                {
                    temArr[i]=listofInt[i];
                }
                else if (i==index)
                {
                    temArr[i]=list.listofInt[i];
                }
                else if(i>index)
                {
                    temArr[i]=listofInt[i-1];
                }
                return true;
            }}
        size=size+1;
        listofInt=temArr;
        return false;
    }

    public boolean removeAll(List1 list1){
        int index=0;
        int[] temArr=new int[size-1];
        for(int i=0;i<size;i++){
            for(int j=0;i<list1.listofInt.length;j++){
            if (listofInt[i]==list1.listofInt[j])
            {
               index=i;
            }}
            if(i<index)
            {
                temArr[i]=listofInt[i];
            }

            else if(i>index)
            {
                temArr[i-1]=listofInt[i];
            }
            return true;
        }
        size=size-1;
        listofInt=temArr;
        return false;
    }

    }
