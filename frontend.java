import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.Bloom;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.Glow;
import javafx.scene.layout.*;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.Stage;
import javafx.scene.text.Text;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.effect.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class frontend extends Application{

  @Override
  public void start(Stage primarystage) throws Exception {
  //Stage --all methhods and events controls:
   primarystage.setTitle("My app");
   primarystage.setResizable(false);
   primarystage.setMaxHeight(500);
   primarystage.setMaxWidth(500);

   //Scene:
   //All Types of Layouts -- ca be used as a Parent Node in  Scene:
   StackPane root = new StackPane();
   BorderPane r2 = new BorderPane();
   FlowPane fpane = new FlowPane();
   Pane pane = new Pane();
   GridPane gpane = new GridPane();
   VBox vbox= new VBox();
   HBox hbox = new HBox();

   //Shapes:
   Rectangle rect = new Rectangle(200, 300);
   Line line = new Line();
   Ellipse ellipse = new Ellipse(100 , 300);
   Arc arc = new Arc();
   Circle circle = new Circle();
   Polygon polygon = new Polygon();
   CubicCurve curve3 = new CubicCurve();
   QuadCurve curve2 = new QuadCurve();

   //Shape properties:(General)
   rect.setFill(Color.BLACK);
   line.setFill(Color.YELLOW);
   line.setSmooth(true);
   line.setStrokeDashOffset(2);
   line.setStrokeType(StrokeType.INSIDE);
   line.setStrokeWidth(3);
   line.setStrokeLineCap(StrokeLineCap.ROUND);
   //for shape -- stroke setting:
   rect.setStrokeLineJoin(StrokeLineJoin.ROUND);

   //line--
   //mostly all shapes have
   // ( from x, from y, width or radius from x, height or radius from y)
   line.setStartX(0); //setting starting X point of Line
   line.setStartY(0); //setting starting Y point of Line
   line.setEndX(100); //setting ending X point of Line
   line.setEndY(200); //setting ending Y point of Line

   //how to connect the shape with the scene.layout:
   Group group = new Group();
   group.getChildren().addAll(circle, rect,line);
   //same for all, but for POLYGON:
   //add points to polygon before:
   polygon.getPoints().addAll(new Double[]{1.4,2.6,4.5,6.4});
   group.getChildren().add(polygon);

   //Gradient:
   //1] Linear and Radial:
   Stop[] stops = new Stop[]{new Stop(0, Color.GOLD), new Stop(1, Color.DARKSLATEGRAY)};
    LinearGradient lg = new LinearGradient(0, 0, 1,0,true, CycleMethod.NO_CYCLE,stops);
    circle.setFill(lg);

    //2] Radial gradient:
   //public RadialGradient(double focusAngle, double focusDistance, double centerX,
   // double centerY, double radius, boolean proportional, CycleMethod cycleMethod, Stops? stops)
   RadialGradient radialGradient = new RadialGradient(0,
           .1,
           100,
           100,
           200,
           false,
           CycleMethod.NO_CYCLE,
           new Stop(0, Color.YELLOW),
           new Stop(1, Color.RED));
   ellipse.setFill(radialGradient);


   //Text:
   Text text = new Text();
   text.setText("Hello, I'm Sarinahhhhhh");
   //u can explore more methods by asking to IDE

   //Effects:
   ColorAdjust colorAdjust = new ColorAdjust();
   colorAdjust.setBrightness(0.4);
   colorAdjust.setContrast(0.1);
   arc.setEffect(colorAdjust);
   //SImilarly other effects are:
   /* ColorInput :

   * */
   // 1. ColorInput - fills a region with color
   Rectangle rect1 = new Rectangle(100, 50);
   ColorInput colorInput = new ColorInput(0, 0, 100, 50, Color.ORANGE); // Fill area with orange
   rect1.setEffect(colorInput);

   // 2. ImageInput - uses an image as an effect
   Rectangle rect2 = new Rectangle(100, 50);
   ImageInput imageInput = new ImageInput(new Image("https://upload.wikimedia.org/wikipedia/commons/3/3f/Jfx-logo.png"));
   rect2.setEffect(imageInput);

   // 3. Blend - blends two effects
   Text blendText = new Text("Blend Effect");
   Blend blend = new Blend();
   blend.setMode(BlendMode.MULTIPLY);
   blend.setBottomInput(new DropShadow(10, Color.RED));
   blend.setTopInput(new Glow(0.7));
   blendText.setFill(Color.YELLOW);
   blendText.setEffect(blend);

   // 4. Bloom - brightens highlights
   Text bloomText = new Text("Bloom Effect");
   bloomText.setFill(Color.LIGHTGREEN);
   bloomText.setEffect(new Bloom(0.8)); // Intensity of bloom

   // 5. Glow - adds a glowing effect
   Text glowText = new Text("Glow Effect");
   glowText.setFill(Color.CYAN);
   glowText.setEffect(new Glow(1.0)); // Full glow

   // 6. BoxBlur - simple blur
   Circle boxBlurCircle = new Circle(30, Color.PINK);
   boxBlurCircle.setEffect(new BoxBlur(5, 5, 3)); // width, height, iterations

   // 7. GaussianBlur - smoother blur
   Circle gaussianBlurCircle = new Circle(30, Color.ORANGE);
   gaussianBlurCircle.setEffect(new GaussianBlur(10)); // radius

   // 8. MotionBlur - directional blur (like movement)
   Circle motionBlurCircle = new Circle(30, Color.BLUE);
   motionBlurCircle.setEffect(new MotionBlur(15, 45)); // radius, angle

   // 9. Reflection - mirror-like reflection
   Text reflectionText = new Text("Reflection");
   reflectionText.setFill(Color.LIGHTBLUE);
   reflectionText.setEffect(new Reflection());

   // 10. SepiaTone - old photo effect
   Text sepiaText = new Text("Sepia Tone");
   sepiaText.setFill(Color.BROWN);
   sepiaText.setEffect(new SepiaTone(0.9)); // level from 0 to 1

   // 11. Shadow - basic shadow
   Rectangle shadowRect = new Rectangle(100, 50, Color.GREEN);
   shadowRect.setEffect(new Shadow(10, Color.BLACK));

   // 12. DropShadow - more realistic shadow
   Text dropShadowText = new Text("Drop Shadow");
   dropShadowText.setFill(Color.WHITE);
   dropShadowText.setEffect(new DropShadow(15, Color.DARKGRAY));

   // 13. InnerShadow - shadow inside the shape
   Circle innerShadowCircle = new Circle(30, Color.YELLOW);
   innerShadowCircle.setEffect(new InnerShadow(10, Color.BLACK));

   // 14. Lighting - adds light shading effect
   Rectangle lightingRect = new Rectangle(100, 50, Color.PURPLE);
   Lighting lighting = new Lighting();
   lighting.setLight(new Light.Distant(45, 60, Color.WHITE)); // Light direction & color
   lightingRect.setEffect(lighting);

   // 15. Light.Spot - spotlight effect
   Circle spotLightCircle = new Circle(30, Color.RED);
   Lighting spotLighting = new Lighting();
   spotLighting.setLight(new Light.Spot()); // x, y, focus, color, concentration
   spotLightCircle.setEffect(spotLighting);

   // Add all nodes to the root layout
   root.getChildren().addAll(
           rect1, rect2, blendText, bloomText, glowText,
           boxBlurCircle, gaussianBlurCircle, motionBlurCircle,
           reflectionText, sepiaText, shadowRect, dropShadowText,
           innerShadowCircle, lightingRect, spotLightCircle
   );

   // Set the scene
   Scene scene = new Scene(root, 400, 1000);
   primarystage.setTitle("All JavaFX Demo");
   primarystage.setScene(scene);

  }

  public static void main(String[] args) {
   launch(args);
  }
 }
