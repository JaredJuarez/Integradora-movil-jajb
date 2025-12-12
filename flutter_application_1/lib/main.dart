import 'package:flutter/material.dart';
import 'screens/home_screen.dart';
import 'screens/places_list_screen.dart';
import 'screens/add_place_screen.dart';
import 'screens/places_map_screen.dart';
import 'models/place.dart';

void main() {
  WidgetsFlutterBinding.ensureInitialized();
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Puntos de interés - TU_NOMBRE',
      theme: ThemeData(primarySwatch: Colors.blue),
      initialRoute: '/',
      routes: {
        '/': (context) => const HomeScreen(),
        '/places': (context) => const PlacesListScreen(),
        '/add': (context) => const AddPlaceScreen(),
        // '/map' handled with arguments
      },
      onGenerateRoute: (settings) {
        if (settings.name == '/map') {
          final args = settings.arguments;
          if (args is List<Place>) {
            return MaterialPageRoute(builder: (_) => PlacesMapScreen(places: args));
          } else if (args is Place) {
            return MaterialPageRoute(builder: (_) => PlacesMapScreen(places: [args]));
          }
        }
        return null;
      },
    );
  }
}
