//On the actual thing, LOW and HIGH are switched

#include <OneWire.h> 
#include <DallasTemperature.h>
#include <ESP8266WiFi.h>
#include <ESP8266WebServer.h>
#include <string.h>
#include <stdlib.h> //Neccessary files
#define ONE_WIRE_BUS D7  //Temperature taker definition
OneWire oneWire(ONE_WIRE_BUS);
DallasTemperature sensors(&oneWire);
String password = "_______";//Set the Wifi information
String ssid = "______" ;
WiFiServer server(80);
String reque  st = "";
String buttonVal = "";
float temp;
int T1 = 30;
int T2 = 30;
int temp1 = 30;
int temp2 = 30;
float between1 = 30;
int buttonPin = D3;
int buttonValue=1;
float between2 = 30;
int Control1 = D5; //Pin to turn on and off the cooker
int Control2 = D4;
String newRequest = "";// tracks requests
String oldRequest = "";
long data[10] = {0,0,0,0,0,0,0,0,0,0}; //saves data
int whichsensor = 0;
int buzzer = D8;

String header = "HTTP/1.1 200 OK\r\nContent-Type: text/html\r\n\r\n";
//Set client
WiFiClient client;
WiFiClient client2;
//Define IPAdresses
IPAddress local_IP(192,168,0,7);
IPAddress gateway(192,168,0,1);
IPAddress subnet(255,255,255,0);
double tempArray[451];

void setup() {
  Serial.begin(115200);
  sensors.begin(); //Begin serial montiro and sensors
  pinMode(Control1, OUTPUT); //Begins necessary controllers
  digitalWrite(Control1, HIGH);
  pinMode(buttonPin, INPUT);
  pinMode(D6, OUTPUT);
  pinMode(D2, OUTPUT);
  pinMode(D1, OUTPUT);
  pinMode(buzzer, OUTPUT);
  pinMode(buttonPin, INPUT_PULLUP);
  pinMode(Control2, OUTPUT);
  digitalWrite(Control2, HIGH);

  for (int rawADC = 0; rawADC < 420; rawADC++) {
      double voltage = rawADC * (3.3 / 1023.0);

    // Thermistor resistance
      double R_therm = (3.3 - voltage) * 2000.0 / voltage;
  
      // Refitted Steinhart-Hart coefficients, I collected data on raw ADC vs actual temperature, and Generative AI helped me generate coefficients
      const double A = -0.000388979;
      const double B =  0.000414409;
      const double C = -0.000000617263;
  
      double logR = log(R_therm);
  
      double invT =
          A +
          B * logR +
          C * logR * logR * logR;
  
      double tempC = (1.0 / invT) - 273.15;

      tempArray[rawADC] = tempC;
  }
  
  WiFi.config(local_IP, gateway, subnet);//Sets wifi and ip adress and starts webserver
  
  WiFi.begin(ssid, password);
  while(WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }
  digitalWrite(D2, HIGH);
  digitalWrite(D1, LOW);
  digitalWrite(D6, LOW);
  Serial.println();
  Serial.println(WiFi.localIP());
  server.begin();
  pinMode(A0, INPUT);
}

void loop() {
  client = server.available();
  if (!client) {return;} //Waits until finds client
  newRequest = client.readStringUntil('\r');
  if (newRequest != oldRequest) { //Make sure it is a new request
    digitalWrite(D2, LOW);
    digitalWrite(D1, HIGH); //Turns on the LED representing starting
    oldRequest =  newRequest;
    int arr_length = newRequest.length()+1;
    Serial.println(newRequest);
    Serial.println(newRequest.length());
    newRequest = newRequest.substring(5,newRequest.length()-9);
    Serial.println(newRequest);
    char char_array[arr_length]; // Separates the data that we need and puts it into a char array
    newRequest.toCharArray(char_array, arr_length); //Splits char array by ","
    char *strings[11];
    char *ptr = strtok(char_array, ",");
    int index = 0;
    while (ptr != NULL) {
      strings[index] = ptr;
      index++;
      ptr = strtok(NULL, ",");
    }
    for (int i = 0; i < 11; i++) { //Sets the char array to the data
      data[i] = (atoi)(strings[i]);//*/
    }
    whichsensor = data[10];
    Serial.println(whichsensor);
    for (int j = 0; j < 5; j++) { //Sets whether to cool, heat, or keep heat
      if (data[2*j]==0) {
        break;
      } else if (takeTemp(whichsensor) >= data[2*j]) {
        cool(data[2*j], Control1);
      } else if (takeTemp(whichsensor) < data[2*j]) {
        heat(data[2*j], Control1);
      }
      keepHeat(data[2*j], data[2*j+1], Control1);
    }
    Serial.println("Your Meal Has Finished Cooking. Enjoy!");
    
    digitalWrite(D1, LOW);
    digitalWrite(D6, HIGH); //Once finished, display to phone and serial monitor
    finish();
  }
  digitalWrite(D6, LOW);
  digitalWrite(D2, HIGH);
  
  client.stop();

  client.print( header );

}
void finish() { //Code to display the finish to the phone
  digitalWrite(Control2, HIGH);
  digitalWrite(Control1, HIGH);
  int Millis = millis();  
  digitalWrite(buzzer, HIGH);
  
  while(buttonValue==1){
    client2 = server.available();
    if (!client2) {
      buttonValue = digitalRead(buttonPin);
      //Serial.println(buttonValue);
      client = server.available();
      client.flush();
      client.println(header);
      client.print("<p>Your Meal Has Finished Cooking. Enjoy!</p>");
    } else {
      newRequest = client2.readStringUntil('\r');
      Serial.println(newRequest);
      oldRequest = newRequest;
      if (newRequest.indexOf("stop") > 0) {
        break;
      }
    }
  }
  digitalWrite(buzzer, LOW);
  client.flush();
  client.println(header);
  client.print("<p>Meal Completed!</p>");
}
double takeTemp(int whichsensor) { 
  //Takes temperature from sensors 
  if (whichsensor == 1) {
    sensors.requestTemperatures();
    double temp2 = sensors.getTempCByIndex(0);
    return temp2;
  } else {
    int rawADC = analogRead(A0);
    return tempArray[rawADC];
  }
}

void PrintData(String tempLeft) {
  //prints data to serial monitor
  //float temp = takeTemp();
  //Serial.print(temp,1);
  //Serial.print(" C | ");
  //Serial.println(tempLeft);
  Serial.print(takeTemp(1));
  Serial.print(", ");
  Serial.print(takeTemp(2));
  Serial.print(", ");
  Serial.println(analogRead(A0));
  delay(500);


}




void heat(int heatTo, int controlPin) {
  //Turns on the heating until the temperature is reached. Turns off heating at 4? below the required temperature
  digitalWrite(controlPin, LOW);
  digitalWrite(Control2, LOW);
  Serial.println("Heating");
  while (takeTemp(whichsensor) <= heatTo-5) {
    client = server.available();
    client.flush();
    client.print(header);
    client.print("<p>Heating</p>");
    client.print("<p> to " + (String)heatTo + " C from " + (String)takeTemp(whichsensor) + " C </p>");
    PrintData("H");
  }
  digitalWrite(controlPin, HIGH);
  //Waits until neccessary temperature is reached
  float hightemp = 0;
  while(takeTemp(whichsensor) < heatTo) {
    if (takeTemp(whichsensor) > hightemp) {
      hightemp = takeTemp(whichsensor);
      digitalWrite(controlPin, HIGH);
    } else if (takeTemp(whichsensor) <= hightemp-0.3) {
      digitalWrite(controlPin, LOW);
    }
    Serial.println(hightemp);
    client = server.available();
    client.flush();
    client.print(header);
    client.print("<p>Waiting</p>");
    client.print("<p> to " + (String)heatTo + " C from " + (String)takeTemp(whichsensor) + " C </p>");
    PrintData("H");
  
  }
  digitalWrite(Control2, HIGH);
}

void cool(int coolTo, int controlPin) {
  //Turns the temperature off until the water cools to a good temperature
  digitalWrite(controlPin, HIGH);
  digitalWrite(Control2, HIGH);
  Serial.println("Cooling");
  while (takeTemp(whichsensor) >= coolTo){
    client = server.available();
    client.flush();
    client.print(header);
    client.print("<p>Cooling </p>");
    client.print("<p> to " + (String)coolTo + " C from " + (String)takeTemp(whichsensor) + " C </p>");
    PrintData("C");
  }
}


void keepHeat(int temp, int coolTime, int controlPin) {
  //Calculates time and only turns on when the temp drops below 1 degree of the temp kept heat of
  Serial.println("Keeping Heat");
  digitalWrite(Control2, LOW);
  double finalTime;
  double j=0;
  long Time=millis();
  int Millis = 0;
  while (j <= coolTime) {
    client = server.available();
    long Time2 = millis();
    double finalTime = (double(Time2-Time)/(1000));
    j+=finalTime;
    Time = millis();
    if (takeTemp(whichsensor)+1<temp){
      digitalWrite(controlPin, LOW);
    } else {
      digitalWrite(controlPin, HIGH);
    }
    if (takeTemp(whichsensor)-1>temp) {
      digitalWrite(Control2, HIGH);
    } else {
      digitalWrite(Control2, LOW);
    }
    Millis = int(coolTime - j);
    String hours = String((Millis/3600));
    String minutes;
    String seconds;
    if (((Millis%3600)/60) < 10) {
      minutes = "0" + String((Millis%3600)/60);
    } else {
      minutes = String((Millis%3600)/60);
    }
    if ((Millis%60) < 10) {
      seconds = "0" + String(Millis%60);
    } else {
      seconds = String(Millis%60);
    }
    PrintData(hours + ":" + minutes + ":" + seconds);
    client.flush();
    client.print(header);
    client.print("<p>Keeping Heat</p>");
    client.print("<p>" + (String)temp + " C for " + hours + ":" + minutes + ":" + seconds + " </p>");
    client.print("<p>Current temperature is " + (String)takeTemp(whichsensor) + " C </p>");
  }
  digitalWrite(controlPin, HIGH);
  digitalWrite(Control2, HIGH);
}
void coolByTime(int coolTime, int controlPin) {
  //Turns off heat until reaches time
  digitalWrite(controlPin, HIGH);
  digitalWrite(Control2, HIGH);
  double finalTime;
  double j=0;
  long Time=millis();
  int Millis = 0;
  Serial.println("Cooling");
  while (j <= coolTime) {
    client = server.available();
    long Time2 = millis();
    double finalTime = (double(Time2-Time)/(1000));
    j+=finalTime;
    Time = millis();
    Millis = int(coolTime - j);
    String hours = String((Millis/3600));
    String minutes;
    String seconds;
    if (((Millis%3600)/60) < 10) {
      minutes = "0" + String((Millis%3600)/60);
    } else {
      minutes = String((Millis%3600)/60);
    }
    if ((Millis%60) < 10) {
      seconds = "0" + String(Millis%60);
    } else {
      seconds = String(Millis%60);
    }
    PrintData(hours + ":" + minutes + ":" + seconds);
    client.flush();
    
    client.print("<p>Cooling</p>");
    client.print("<p>" + (String)takeTemp(whichsensor) + " C | " + hours + ":" + minutes + ":" + seconds + " Left </p>");
  }
}
