package com.example.image_uplodeserver

object uplode_phpcode {

//
//    <?php
//
//    $host = "localhost";
//    $username = "root";
//    $password = "";
//    $dbname = "sowrovbd";
//
//    $con = mysqli_connect($host, $username, $password, $dbname);
//    if (mysqli_connect_errno()) {
//        echo "Failed to connect to MySQL: " . mysqli_connect_error();
//    }
//
//
//    $response = array();
//
//    if ($_SERVER["REQUEST_METHOD"] == "POST") {
//        if (isset($_FILES['image']) && isset($_POST['image_name'])) {
//            $image_name = $_POST['image_name'];
//            $file = $_FILES['image'];
//            $upload_dir = "uploads/";
//            $file_name = basename($file['name']);
//            $target_path = $upload_dir . $file_name;
//
//            // Create uploads directory if it doesn't exist
//            if (!file_exists($upload_dir)) {
//            mkdir($upload_dir, 0777, true);
//        }
//
//            // Move the uploaded file to the uploads directory
//            if (move_uploaded_file($file['tmp_name'], $target_path)) {
//            // Insert the image path into the database
//            $sql = "INSERT INTO images (image_name, image_path) VALUES ('$image_name', '$target_path')";
//            if (mysqli_query($con, $sql)) {
//            $response['success'] = true;
//            $response['message'] = "Image uploaded successfully";
//        } else {
//            $response['success'] = false;
//            $response['message'] = "Failed to save image path to database";
//        }
//        } else {
//            $response['success'] = false;
//            $response['message'] = "Failed to upload image";
//        }
//        } else {
//            $response['success'] = false;
//            $response['message'] = "Image or image name not provided";
//        }
//    } else {
//        $response['success'] = false;
//        $response['message'] = "Invalid request method";
//    }
//
//    echo json_encode($response);
//    mysqli_close($con);
//    ?>
//
//









}