package Q1_TrainingProgress;
import java.util.ArrayList;
import java.util.List;

abstract class Trainee {
    protected String id;
    protected String name;
    protected String trainingType;

    public Trainee(String id, String name, String trainingType) {
        this.id = id;
        this.name = name;
        this.trainingType = trainingType;
    }

    abstract double calculateProgressScore();

    public void displayDetails() {
        System.out.println(id + " - " + name + " - " + trainingType);
    }
}

class TechnicalTrainee extends Trainee {
    private int modulesCompleted;

    public TechnicalTrainee(String id, String name, String trainingType, int modulesCompleted) {
        super(id, name, trainingType);
        this.modulesCompleted = modulesCompleted;
    }

    @Override
    double calculateProgressScore() {
        return modulesCompleted * 10.0;
    }
}

class SoftSkillTrainee extends Trainee {
    private int sessionsAttended;

    public SoftSkillTrainee(String id, String name, String trainingType, int sessionsAttended) {
        super(id, name, trainingType);
        this.sessionsAttended = sessionsAttended;
    }

    @Override
    double calculateProgressScore() {
        return sessionsAttended * 8.0;
    }
}

class TrainingReport {
    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void generateReport() {
        System.out.println("Trainee Details:");

        Trainee topPerformer = null;
        double highestScore = 0.0;

        for (Trainee trainee : trainees) {
            trainee.displayDetails();
            double score = trainee.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > highestScore) {
                highestScore = score;
                topPerformer = trainee;
            }
        }

        System.out.println("Top Performer:");
        System.out.println(topPerformer.name + " with a score of " + highestScore);
    }
}

public class Main {
    public static void main(String[] args) {

        List<Trainee> trainees = new ArrayList<>();

        trainees.add(new TechnicalTrainee("T01", "Amit", "Technical", 12));
        trainees.add(new SoftSkillTrainee("T02", "Neha", "Soft Skill", 15));
        trainees.add(new TechnicalTrainee("T03", "Rohit", "Technical", 9));
        trainees.add(new SoftSkillTrainee("T04", "Sneha", "Soft Skill", 20));

        TrainingReport report = new TrainingReport(trainees);
        report.generateReport();
    }
}