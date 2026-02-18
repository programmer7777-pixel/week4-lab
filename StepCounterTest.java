class StepCounter{
    static int totalStepsAllUsers;
    private int individualSteps;

    public void Walk(int steps){
        totalStepsAllUsers+=steps;
        individualSteps+=steps;
    }

    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }

    public static void setTotalStepsAllUsers(int totalStepsAllUsers) {
        StepCounter.totalStepsAllUsers = totalStepsAllUsers;
    }

    public int getIndividualSteps() {
        return individualSteps;
    }

    public void setIndividualSteps(int individualSteps) {
        this.individualSteps = individualSteps;
    }

    public static void resetGlobalSteps(){
        totalStepsAllUsers=0;
    }
}

public class StepCounterTest{
    public static void main(String[] args){

        StepCounter userA=new StepCounter();
        StepCounter userB=new StepCounter();

        userA.Walk(30);
        userB.Walk(50);

        System.out.println("The amount of steps of userA: "+userA.getIndividualSteps());
        System.out.println("The amount of steps of userB: "+userB.getIndividualSteps());
        System.out.println("The amount of steps of both users: "+StepCounter.getTotalStepsAllUsers());


    }
}
