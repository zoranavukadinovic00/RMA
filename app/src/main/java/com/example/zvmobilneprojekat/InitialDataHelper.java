package com.example.zvmobilneprojekat;

import android.content.Context;

public class InitialDataHelper {

    private TrainingManager trainingManager;

    public InitialDataHelper(Context context) {
        trainingManager = new TrainingManager(context);
    }

    public void initializeDefaultTrainings() {

        if (trainingManager.getAllTrainings().isEmpty()) {

            trainingManager.addTraining(new Training("Cardio", "Kardiovaskularni trening za poboljšanje izdržljivosti"));
            trainingManager.addTraining(new Training("Strength Training", "Trening snage sa tegovima i mašinama"));
            trainingManager.addTraining(new Training("Yoga", "Yoga sesija za fleksibilnost i opuštanje"));
            trainingManager.addTraining(new Training("CrossFit", "Visokointenzivni funkcionalni trening"));
            trainingManager.addTraining(new Training("Pilates", "Pilates vežbe za jačanje jezgra"));
            trainingManager.addTraining(new Training("Zumba", "Ples i aerobik u ritmu muzike"));
        }
    }
}