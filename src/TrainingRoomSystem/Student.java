package TrainingRoomSystem;

public class Student {
    private int IDStudent;
    private String NameStudent;
    private double Mark1;
    private double Mark2;
    private double Mark3;

    public Student(int IDStudent ,String NameStudent , double Mark1 ,double Mark2,double Mark3){
        this.IDStudent =IDStudent;
        this.NameStudent =NameStudent;
        this.Mark1 =Mark1;
        this.Mark2 =Mark2;
        this.Mark3 =Mark3;
    }

    public String getNameStudent() {
        return NameStudent;
    }

    double Average;
    public double calculateAverage(){
        Average =(Mark1+Mark2+Mark3)/3;
        return Average ;
    }
     String status;
    public String getStatus(){
        if (Average >= 50){
           status= " ناجح ";
        }else {
            status= " راسب ";
        }
        return status;
    }


}
