
package hei.school;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Exercise {

    private Long id;
    private Long teacherId;
    private String title;
    private String description;
    private double maxPoints;
    private LocalDate deadline;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    public void setMaxPoints(double maxPoints) {
        this.maxPoints = maxPoints;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    /**
     * Calcule la note finale sur 20 après application
     * de la pénalité de retard.
     *
     * 10 % de pénalité par jour de retard entamé.
     * Pénalité maximale : 50 %.
     */
    public double calculateFinalGrade(double rawPoints, LocalDate submittedDate) {

        if (maxPoints <= 0) {
            throw new IllegalStateException(
                    "Le maximum de points doit être supérieur à zéro."
            );
        }

        if (rawPoints < 0 || rawPoints > maxPoints) {
            throw new IllegalArgumentException(
                    "Les points obtenus doivent être compris entre 0 et le maximum."
            );
        }

        long daysLate = Math.max(
                0,
                ChronoUnit.DAYS.between(deadline, submittedDate)
        );

        // 10 % par jour de retard, avec un maximum de 50 %
        long penaltyPercent = Math.min(daysLate * 10, 50);

        // Conversion de la note brute en note sur 20
        BigDecimal rawGrade = BigDecimal.valueOf(rawPoints)
                .multiply(BigDecimal.valueOf(20))
                .divide(
                        BigDecimal.valueOf(maxPoints),
                        10,
                        RoundingMode.HALF_UP
                );

        // Application de la pénalité et arrondi à une décimale
        BigDecimal finalGrade = rawGrade
                .multiply(BigDecimal.valueOf(100 - penaltyPercent))
                .divide(
                        BigDecimal.valueOf(100),
                        1,
                        RoundingMode.HALF_UP
                );

        // La note ne peut jamais être négative
        return finalGrade.max(BigDecimal.ZERO).doubleValue();
    }
}
