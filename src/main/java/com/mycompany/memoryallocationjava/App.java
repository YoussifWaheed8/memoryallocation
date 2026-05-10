package com.mycompany.memoryallocationjava;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;

public class App extends Application {

    MemoryManager manager;

    Process currentProcess;

    int expectedSegments = 0;
    int addedSegments = 0;

    TextArea outputArea;
    TextArea segmentTableArea;

    VBox memoryView;

    @Override
    public void start(Stage stage) {

        // ================= MEMORY =================

        TextField memoryField = new TextField();
        memoryField.setPromptText("Total Memory Size");

        Button createMemoryButton =
                new Button("Create Memory");

        // ================= HOLES =================

        TextField holeStartField = new TextField();
        holeStartField.setPromptText("Hole Start");

        TextField holeSizeField = new TextField();
        holeSizeField.setPromptText("Hole Size");

        Button addHoleButton =
                new Button("Add Hole");

        // ================= PROCESS =================

        TextField processNameField = new TextField();
        processNameField.setPromptText("Process Name");

        TextField numberOfSegmentsField =
                new TextField();

        numberOfSegmentsField.setPromptText(
                "Number of Segments"
        );

        Button createProcessButton =
                new Button("Create Process");

        // ================= SEGMENTS =================

        TextField segmentNameField = new TextField();
        segmentNameField.setPromptText("Segment Name");

        TextField segmentSizeField = new TextField();
        segmentSizeField.setPromptText("Segment Size");

        Button addSegmentButton =
                new Button("Add Segment");

        // ================= ALLOCATION =================

        ComboBox<String> methodBox =
                new ComboBox<>();

        methodBox.getItems().addAll(
                "First Fit",
                "Best Fit"
        );

        methodBox.setPromptText(
                "Allocation Method"
        );

        Button allocateButton =
                new Button("Allocate Process");

        // ================= DEALLOCATION =================

        TextField deallocateField =
                new TextField();

        deallocateField.setPromptText(
                "Process To Deallocate"
        );

        Button deallocateButton =
                new Button("Deallocate");

        // ================= OUTPUT =================

        outputArea = new TextArea();

        outputArea.setPrefHeight(400);

        outputArea.setEditable(false);

        // ================= SEGMENT TABLE =================

        segmentTableArea = new TextArea();

        segmentTableArea.setPrefHeight(250);

        segmentTableArea.setEditable(false);

        // ================= MEMORY VIEW =================

        memoryView = new VBox(2);

        memoryView.setPrefWidth(380);

        memoryView.setPadding(new Insets(10));

        memoryView.setStyle(
                "-fx-border-color: black;"
                        + "-fx-background-color: white;"
        );

        // =================================================
        // CREATE MEMORY
        // =================================================

        createMemoryButton.setOnAction(e -> {

            int size =
                    Integer.parseInt(memoryField.getText());

            manager = new MemoryManager(size);

            outputArea.appendText(
                    "Memory Created: "
                            + size
                            + "\n"
            );

            drawMemory();

            updateSegmentTable();
        });

        // =================================================
        // ADD HOLE
        // =================================================

        addHoleButton.setOnAction(e -> {

            int start =
                    Integer.parseInt(holeStartField.getText());

            int size =
                    Integer.parseInt(holeSizeField.getText());

            manager.addHole(start, size);

            outputArea.appendText(
                    "Hole Added -> Start: "
                            + start
                            + " Size: "
                            + size
                            + "\n"
            );

            holeStartField.clear();

            holeSizeField.clear();

            drawMemory();

            updateSegmentTable();
        });

        // =================================================
        // CREATE PROCESS
        // =================================================

        createProcessButton.setOnAction(e -> {

            currentProcess =
                    new Process(processNameField.getText());

            expectedSegments =
                    Integer.parseInt(
                            numberOfSegmentsField.getText()
                    );

            addedSegments = 0;

            outputArea.appendText(
                    "Process Created: "
                            + processNameField.getText()
                            + "\n"
            );
        });

        // =================================================
        // ADD SEGMENT
        // =================================================

        addSegmentButton.setOnAction(e -> {

            if (currentProcess == null) {

                outputArea.appendText(
                        "Create Process First\n"
                );

                return;
            }

            if (addedSegments >= expectedSegments) {

                outputArea.appendText(
                        "All Segments Already Added\n"
                );

                return;
            }

            String segmentName =
                    segmentNameField.getText();

            int segmentSize =
                    Integer.parseInt(
                            segmentSizeField.getText()
                    );

            currentProcess.addSegment(
                    new Segment(
                            segmentName,
                            segmentSize
                    )
            );

            addedSegments++;

            outputArea.appendText(
                    "Segment Added -> "
                            + segmentName
                            + " Size: "
                            + segmentSize
                            + "\n"
            );

            segmentNameField.clear();

            segmentSizeField.clear();
        });

        // =================================================
        // ALLOCATE
        // =================================================

        allocateButton.setOnAction(e -> {

            if (currentProcess == null) {

                outputArea.appendText(
                        "No Process Created\n"
                );

                return;
            }

            if (addedSegments < expectedSegments) {

                outputArea.appendText(
                        "Add All Segments First\n"
                );

                return;
            }

            if (methodBox.getValue() == null) {

                outputArea.appendText(
                        "Choose Allocation Method\n"
                );

                return;
            }

            boolean allocated;

            if (methodBox.getValue().equals("First Fit")) {

                allocated =
                        manager.allocateFirstFit(
                                currentProcess
                        );

            } else {

                allocated =
                        manager.allocateBestFit(
                                currentProcess
                        );
            }

            if (allocated) {

                outputArea.appendText(
                        currentProcess.processName
                                + " Allocated Using "
                                + methodBox.getValue()
                                + "\n"
                );

            } else {

                outputArea.appendText(
                        currentProcess.processName
                                + " Does Not Fit\n"
                );
            }

            drawMemory();

            updateSegmentTable();

            currentProcess = null;

            expectedSegments = 0;

            addedSegments = 0;
        });

        // =================================================
        // DEALLOCATE
        // =================================================

        deallocateButton.setOnAction(e -> {

            manager.deallocateProcess(
                    deallocateField.getText()
            );

            outputArea.appendText(
                    "Process "
                            + deallocateField.getText()
                            + " Deallocated\n"
            );

            drawMemory();

            updateSegmentTable();

            deallocateField.clear();
        });

        // =================================================
        // LAYOUTS
        // =================================================

        HBox memoryBox = new HBox(
                10,
                memoryField,
                createMemoryButton
        );

        HBox holeBox = new HBox(
                10,
                holeStartField,
                holeSizeField,
                addHoleButton
        );

        HBox processBox = new HBox(
                10,
                processNameField,
                numberOfSegmentsField,
                createProcessButton
        );

        HBox segmentBox = new HBox(
                10,
                segmentNameField,
                segmentSizeField,
                addSegmentButton
        );

        HBox allocationBox = new HBox(
                10,
                methodBox,
                allocateButton
        );

        HBox deallocateBox = new HBox(
                10,
                deallocateField,
                deallocateButton
        );

        VBox leftSide = new VBox(
                15,
                memoryBox,
                holeBox,
                processBox,
                segmentBox,
                allocationBox,
                deallocateBox,
                outputArea
        );

        leftSide.setPadding(new Insets(20));

        VBox rightSide = new VBox(
                10,
                new Label("Memory Layout"),
                memoryView,
                new Label("Segment Tables"),
                segmentTableArea
        );

        rightSide.setPadding(new Insets(20));

        HBox root = new HBox(
                20,
                leftSide,
                rightSide
        );

        Scene scene =
                new Scene(root, 1400, 800);

        stage.setTitle(
                "Memory Allocation Project"
        );

        stage.setScene(scene);

        stage.show();
    }

    // =================================================
    // DRAW MEMORY
    // =================================================

    public void drawMemory() {

        memoryView.getChildren().clear();

        if (manager == null) {
            return;
        }

        ArrayList<MemoryItem> items =
                new ArrayList<>();

        // HOLES
        for (Hole h : manager.getHoles()) {

            items.add(
                    new MemoryItem(
                            h.start,
                            h.size,
                            "Hole"
                    )
            );
        }

        // PROCESSES
        for (Process p : manager.getProcesses()) {

            for (Segment s : p.segments) {

                items.add(
                        new MemoryItem(
                                s.baseAddress,
                                s.size,
                                p.processName
                                        + " - "
                                        + s.name
                        )
                );
            }
        }

        // SORT
        items.sort(
                (a, b)
                        -> a.start - b.start
        );

        // DRAW
        for (MemoryItem item : items) {

            double height =
                    Math.max(
                            35,
                            (item.size * 500.0)
                                    / manager.totalMemorySize
                    );

            Rectangle rect =
                    new Rectangle(340, height);

            if (item.name.equals("Hole")) {

                rect.setFill(Color.LIGHTGRAY);

            } else {

                rect.setFill(Color.LIGHTBLUE);
            }

            rect.setStroke(Color.BLACK);

            Label label = new Label(
                    item.start
                            + " - "
                            + (item.start + item.size)
                            + " | "
                            + item.name
                            + " | Size: "
                            + item.size
            );

            StackPane block =
                    new StackPane(rect, label);

            memoryView.getChildren().add(block);
        }
    }

    // =================================================
    // UPDATE SEGMENT TABLE
    // =================================================

    public void updateSegmentTable() {

        segmentTableArea.clear();

        segmentTableArea.appendText(
                "===== Segment Tables =====\n"
        );

        if (manager == null
                || manager.getProcesses().isEmpty()) {

            segmentTableArea.appendText(
                    "No Allocated Processes\n"
            );

            return;
        }

        for (Process p : manager.getProcesses()) {

            segmentTableArea.appendText(
                    "\nProcess: "
                            + p.processName
                            + "\n"
            );

            segmentTableArea.appendText(
                    "Segment\tBase\tSize\n"
            );

            for (Segment s : p.segments) {

                segmentTableArea.appendText(
                        s.name
                                + "\t\t"
                                + s.baseAddress
                                + "\t"
                                + s.size
                                + "\n"
                );
            }
        }
    }

    // =================================================
    // MEMORY ITEM
    // =================================================

    static class MemoryItem {

        int start;

        int size;

        String name;

        MemoryItem(
                int start,
                int size,
                String name
        ) {

            this.start = start;

            this.size = size;

            this.name = name;
        }
    }

    public static void main(String[] args) {

        launch();
    }
}