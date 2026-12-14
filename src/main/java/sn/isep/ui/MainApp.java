package sn.isep.ui;
import javafx.application.Application;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import sn.isep.dao.OffreDao;
import sn.isep.dao.UtilisateurDao;
import sn.isep.dao.OffreDaoJdbc;
import sn.isep.dao.UtilisateurDaoJdbc;
import sn.isep.modele.*;
import java.util.*;


public class MainApp extends Application {
 private final OffreDao offres=new OffreDaoJdbc();
 private final UtilisateurDao utilisateurs=new UtilisateurDaoJdbc();
 private final Map<Long,Integer> panier=new LinkedHashMap<>();
 private Utilisateur session;
 private final ListView<Offre> liste=new ListView<>();
 private final Label statut=new Label("Connectez-vous pour accéder à votre espace.");
 @Override public void start(Stage stage){
  stage.setTitle("Place de marché multi-vendeurs — ISEP");
  TextField email=new TextField("client@market.sn"); PasswordField mdp=new PasswordField();mdp.setPromptText("Mot de passe");
  Button connexion=new Button("Se connecter");
  Button visiteur=new Button("Continuer comme visiteur");
  HBox auth=new HBox(8,email,mdp,connexion,visiteur);
  TextField recherche = new TextField();
recherche.setPromptText("Rechercher un produit...");

TextField prixMin = new TextField();
prixMin.setPromptText("Prix minimum");

TextField prixMax = new TextField();
prixMax.setPromptText("Prix maximum");

CheckBox disponible = new CheckBox("Disponible uniquement");
  Button chercher=new Button("Rechercher");
  Button ajouter=new Button("Ajouter au panier");
  Button payer=new Button("Valider et payer (simulation)");
  HBox actions=new HBox(8,recherche,chercher,ajouter,payer);
  VBox root=new VBox(12,new Label("PLACE DE MARCHÉ MULTI-VENDEURS"),new Label("Catalogue des offres"),auth,actions,liste,statut);
  root.setPadding(new Insets(18)); VBox.setVgrow(liste,Priority.ALWAYS);
  connexion.setOnAction(e->{try{
   // Le hachage est à initialiser avec un mot de passe PBKDF2 réel dans l'étape de sécurisation.
   var u=utilisateurs.authentifier(
    email.getText().trim(),
    mdp.getText().toCharArray()
);
   if(u.isPresent()){session=u.get();statut.setText("Connecté : "+session.nom()+" ("+session.role()+")");}
   else statut.setText("Identifiants invalides. Configurez d'abord un compte et son hash.");
  }catch(Exception ex){statut.setText("Connexion BD impossible : "+ex.getMessage());}});
  visiteur.setOnAction(e->{session=null;statut.setText("Mode visiteur : consultation du catalogue.");});
  chercher.setOnAction(e->charger(recherche.getText()));
  ajouter.setOnAction(e->{Offre o=liste.getSelectionModel().getSelectedItem();if(o==null){statut.setText("Sélectionnez une offre.");return;}panier.merge(o.id(),1,Integer::sum);statut.setText("Panier : "+panier.size()+" offre(s), quantités enregistrées en mémoire.");});
  payer.setOnAction(e->{
   if(session==null||session.role()!=Role.CLIENT){statut.setText("Connectez-vous avec un compte CLIENT pour commander.");return;}
   if(panier.isEmpty()){statut.setText("Votre panier est vide.");return;}
   statut.setText("Le panier est prêt. Pour cette version pédagogique, utilisez la couche CommandeService pour valider et payer.");
  });
  charger("");
  stage.setScene(new Scene(root,1000,650));stage.show();
 }
 private void charger(String q){try{liste.setItems(FXCollections.observableArrayList(offres.rechercher(q==null?"":q)));statut.setText(liste.getItems().size()+" offre(s) trouvée(s).");}catch(Exception ex){statut.setText("Erreur de chargement : "+ex.getMessage());}}
 public static void main(String[] args){launch(args);}
}
