package com.example.spotibro;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class HelloApplication extends Application {

    // 1. Le modèle d'une chanson
    static class Chanson {
        String titre;
        String artiste;
        String fichierAudio;
        String fichierPochette;

        public Chanson(String titre, String artiste, String fichierAudio, String fichierPochette) {
            this.titre = titre;
            this.artiste = artiste;
            this.fichierAudio = fichierAudio;
            this.fichierPochette = fichierPochette;
        }
    }

    // Variables de la playlist et du lecteur
    private List<Chanson> playlist = new ArrayList<>();
    private int pisteActuelle = 0;
    private MediaPlayer mediaPlayer;
    private boolean enLecture = false;


    // Éléments visuels
    private ImageView pochetteView = new ImageView();
    private Label lblTitre = new Label();
    private Label lblArtiste = new Label();
    private Label lblTemps = new Label("00:00 / 00:00");
    private Slider barreProgression = new Slider();
    private Slider barreVolume = new Slider(0, 1, 0.5);

    private Button btnPrecedent = new Button("⏮");
    private Button btnPlayPause = new Button("▶ Lecture");
    private Button btnSuivant = new Button("⏭");

    @Override
    public void start(Stage stage) {
        // 2. Remplissage de ta playlist (6 musiques)
        playlist.add(new Chanson("Musique 1", "Artiste 1", "musique1.mp3", "pochette1.jpg"));
        playlist.add(new Chanson("Musique 2", "Artiste 2", "musique2.mp3", "pochette2.jpg"));
        playlist.add(new Chanson("Musique 3", "Artiste 3", "musique3.mp3", "pochette3.jpg"));
        playlist.add(new Chanson("Musique 4", "Artiste 4", "musique4.mp3", "pochette4.jpg"));
        playlist.add(new Chanson("Musique 5", "Artiste 5", "musique5.mp3", "pochette5.jpg"));
        playlist.add(new Chanson("Musique 6", "Artiste 6", "musique6.mp3", "pochette6.jpg"));

        // 3. Design de l'interface (style lecteur moderne sombre)
        pochetteView.setFitWidth(220);
        pochetteView.setFitHeight(220);
        pochetteView.setPreserveRatio(true);

        lblTitre.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: white;");
        lblArtiste.setStyle("-fx-font-size: 14px; -fx-text-fill: #b3b3b3;");
        lblTemps.setStyle("-fx-font-size: 12px; -fx-text-fill: #b3b3b3;");

        // Style des boutons
        String styleBouton = "-fx-background-color: #1db954; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 20; -fx-padding: 8 18;";
        btnPrecedent.setStyle(styleBouton);
        btnPlayPause.setStyle(styleBouton);
        btnSuivant.setStyle(styleBouton);

        // Barre de boutons
        HBox controles = new HBox(15, btnPrecedent, btnPlayPause, btnSuivant);
        controles.setAlignment(Pos.CENTER);

        // Barre de volume
        Label lblVol = new Label("🔊");
        lblVol.setStyle("-fx-text-fill: white;");
        barreVolume.setPrefWidth(120);
        HBox zoneVolume = new HBox(10, lblVol, barreVolume);
        zoneVolume.setAlignment(Pos.CENTER);

        // Conteneur principal
        VBox root = new VBox(15, pochetteView, lblTitre, lblArtiste, barreProgression, lblTemps, controles, zoneVolume);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));
        root.setStyle("-fx-background-color: #121212;");

        // 4. Actions des boutons et curseurs
        btnPlayPause.setOnAction(e -> {
            if (mediaPlayer == null) return;
            if (enLecture) {
                mediaPlayer.pause();
                btnPlayPause.setText("▶ Lecture");
                enLecture = false;
            } else {
                mediaPlayer.play();
                btnPlayPause.setText("⏸ Pause");
                enLecture = true;
            }
        });

        btnSuivant.setOnAction(e -> {
            pisteActuelle = (pisteActuelle + 1) % playlist.size();
            chargerPiste(true);
        });

        btnPrecedent.setOnAction(e -> {
            pisteActuelle = (pisteActuelle - 1 + playlist.size()) % playlist.size();
            chargerPiste(true);
        });

        // Déplacer le curseur pour avancer/reculer dans la chanson
        barreProgression.setOnMouseReleased(e -> {
            if (mediaPlayer != null) {
                mediaPlayer.seek(Duration.seconds(barreProgression.getValue()));
            }
        });

        // Charger la première piste au démarrage
        chargerPiste(false);

        Scene scene = new Scene(root, 380, 500);
        stage.setTitle("Mon Lecteur MP3");
        stage.setScene(scene);
        stage.show();
    }

    // Fonction qui charge une chanson et sa pochette
    private void chargerPiste(boolean lancerAutomatiquement) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }

        Chanson c = playlist.get(pisteActuelle);
        lblTitre.setText(c.titre);
        lblArtiste.setText(c.artiste);

        // Charger la pochette
        InputStream fluxImg = getClass().getResourceAsStream("/pochettes/" + c.fichierPochette);
        if (fluxImg != null) {
            pochetteView.setImage(new Image(fluxImg));
        } else {
            pochetteView.setImage(null);
        }

        // Charger le fichier MP3
        URL urlAudio = getClass().getResource("/musiques/" + c.fichierAudio);
        if (urlAudio != null) {
            Media media = new Media(urlAudio.toString());
            mediaPlayer = new MediaPlayer(media);


            // Relier le volume au curseur
            mediaPlayer.volumeProperty().bind(barreVolume.valueProperty());

            // Configurer la durée totale dès que le MP3 est prêt
            mediaPlayer.setOnReady(() -> {
                Duration total = media.getDuration();
                barreProgression.setMax(total.toSeconds());
                lblTemps.setText("00:00 / " + formaterTemps(total));
            });

            // Faire avancer la barre pendant la lecture
            mediaPlayer.currentTimeProperty().addListener((obs, ancienTemps, nouveauTemps) -> {
                if (!barreProgression.isPressed()) {
                    barreProgression.setValue(nouveauTemps.toSeconds());
                }
                Duration total = media.getDuration();
                lblTemps.setText(formaterTemps(nouveauTemps) + " / " + formaterTemps(total));
            });

            // Passer automatiquement à la chanson suivante à la fin
            mediaPlayer.setOnEndOfMedia(() -> btnSuivant.fire());

            if (lancerAutomatiquement) {
                mediaPlayer.play();
                btnPlayPause.setText("⏸ Pause");
                enLecture = true;
            } else {
                btnPlayPause.setText("▶ Lecture");
                enLecture = false;
            }
        } else {
            lblArtiste.setText("⚠️ Fichier introuvable : " + c.fichierAudio);
        }
    }

    // Transforme les secondes en format 02:45
    private String formaterTemps(Duration duree) {
        int secondesTotales = (int) Math.floor(duree.toSeconds());
        int minutes = secondesTotales / 60;
        int secondes = secondesTotales % 60;
        return String.format("%02d:%02d", minutes, secondes);
    }

    public static void main(String[] args) {
        launch();
    }
}