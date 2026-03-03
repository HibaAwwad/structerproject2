public class Martyr {

        String  name;
        String date;
        String age;
        String location;
        String district;
        String gender;

        public Martyr(){

        }

        public Martyr(String name, String date, String age, String location, String district, String gender) {
            this.name = name;
            this.date = date;
            this.age=age;
            this.location=location;
            this.district=district;
            this.gender = gender;

        }
        public Martyr(String name, String date, String age, String location, String gender) {
            this.name = name;
            this.date = date;
            this.age=age;
            this.location=location;
            this.gender = gender;

        }

        public Martyr(String name,String date,  String age, String gender) {
            this.name = name;
            this.date=date;
            this.age=age;
            this.gender = gender;

        }


        public Martyr(String district) {

            this.district=district;
        }

        public Martyr(String name, int age, String gender) {
        }

        public String getName() {

            return name;
        }

        public void setName(String name) {

            this.name = name;
        }

        public String getDate() {

            return date;
        }

        public void setDate(String date) {

            this.date = date;
        }

        public String getAge() {

            return age;
        }

        public void setAge(String age) {

            this.age = age;
        }

        public String getGender() {

            return gender;
        }

        public void setGender(String gender) {

            this.gender = gender;
        }

        public String getLocation() {

            return location;
        }

        public void setLocation(String location) {

            this.location = location;
        }

        public String getDistrict() {

            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }
        @Override
        public String toString() {
            return "[Name " + name + ", Date" + date + "Age" + age + "Location" + location +"District" + district +"Gender" + gender + "]";
        }

    }


