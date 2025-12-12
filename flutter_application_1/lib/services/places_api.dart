import 'package:dio/dio.dart';
import '../models/place.dart';

class PlacesApi {
  // Base URL SIN /places al final
  final Dio _dio = Dio(BaseOptions(baseUrl: "http://192.168.109.163:8080"));

  Future<List<Place>> getPlaces() async {
    final response = await _dio.get("/places");
    final data = response.data as List;
    return data.map((json) => Place.fromJson(json)).toList();
  }

  Future<Place> createPlace(String name, String description, double lat, double lng) async {
    final response = await _dio.post(
      "/places",
      data: {
        "name": name,
        "description": description,
        "lat": lat,
        "lng": lng,
      },
    );

    return Place.fromJson(response.data);
  }

  Future<void> deletePlace(String id) async {
    await _dio.delete("/places/$id");
  }
}
