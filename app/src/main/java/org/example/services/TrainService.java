package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainService {

    private List<Train> trainList;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String TRAINS_PATH = "app/src/main/java/org/example/localDb/trains.json";


    public TrainService() throws IOException {
        File train  = new  File(TRAINS_PATH);
        trainList = objectMapper.readValue(train, new TypeReference<List<Train>>() {});

    }

    public List<Train> searchTrains(String src , String dest) {
        return trainList.stream().filter(train -> validTrain(train, src,dest)).collect(Collectors.toList());
    }



    public void addTrain(Train train) throws IOException {
        Optional<Train> existingTrain = trainList.stream()
                .filter(train1 ->train1.getTrainId().equalsIgnoreCase(train.getTrainId()) )
                .findFirst();

        if(existingTrain.isPresent()){
            updateTrain(train);
        }else{
            trainList.add(train);
            saveTrainListToFile();
        }
    }

    private void saveTrainListToFile() throws IOException {
        try{
        File trainsFile = new File(TRAINS_PATH);
        objectMapper.writeValue(trainsFile, trainList);

        } catch (IOException e) {
            System.out.println("Error writing trains to file");
        }
    }

    private void updateTrain(Train updatedTrain) throws IOException {
        OptionalInt index = IntStream.range(0, trainList.size())
                .filter(i -> trainList.get(i).getTrainId().equalsIgnoreCase(updatedTrain.getTrainId()))
                .findFirst();

        if(index.isPresent()){
            trainList.set(index.getAsInt(), updatedTrain);
            saveTrainListToFile();

        }else{
            addTrain(updatedTrain);
        }
    }

    public boolean validTrain(Train train, String s, String d){
        List<String> stationOrder = train.getStations();

        int srcIndex = stationOrder.indexOf(s.toLowerCase());
        int destIndex = stationOrder.indexOf(d.toLowerCase());

        return (srcIndex!=-1 && destIndex!=-1 && srcIndex<destIndex);
    }



}
