package main

import (
	"encoding/json"
	"net/http"
)

type BasicResponse struct {
	Message string `json:"message"`
}

func main() {
	mux := http.NewServeMux()

	mux.HandleFunc("/", func(w http.ResponseWriter, r *http.Request) {
		response := BasicResponse{Message: "Hello World"}
		responseJson, err := json.Marshal(response)

		if err != nil {
			w.WriteHeader(http.StatusInternalServerError)
			if _, err := w.Write([]byte(err.Error())); err != nil {
				return
			}
		}

		w.Header().Set("Content-Type", "application/responseJson")
		if _, err := w.Write(responseJson); err != nil {
			return
		}
	})

	err := http.ListenAndServe(":8080", mux)
	if err != nil {
		return
	}
}
