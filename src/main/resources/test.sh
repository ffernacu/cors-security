#!/bin/bash

# Print a message to indicate what the script is doing
echo "Executing curl command: GET http://localhost:8080/api/v1 with Origin header"
# Execute the curl command and display the output
curl -i -X GET "http://localhost:8080/api/v1" -H "Origin: https://www.google.com"
echo ""
echo ""
# Print a message to indicate what the script is doing
echo "Executing curl command: POST http://localhost:8080/api/v1 with Origin header"
# Execute the curl command and display the output
curl -i -X POST "http://localhost:8080/api/v1" -H "Origin: https://www.google.com"
echo ""
echo ""
# Print a message to indicate what the script is doing
echo "Executing curl command: PUT http://localhost:8080/api/v1 with Origin header"
# Execute the curl command and display the output
curl -i -X PUT "http://localhost:8080/api/v1" -H "Origin: https://www.google.com"
# Add a pause command to keep the terminal open
echo "" # Add a newline for better formatting
read -n 1 -s -r -p "Press any key to close this window..."
