(ns render
  (:require
   [expectations.clojure.test :refer [defexpect expect]]
   [flower.eval :as eval :refer [empty-fragment]]))

(defn fragment [s] {:content s :filetype "html"})
(defn render [s] (eval/render-file s "<render-test>.html"))
(defn expect-render [& args]
  (doseq [[expanded sunflower] (partition 2 args)]
    (expect expanded (render sunflower) sunflower)))

(defexpect edge-cases
  (expect-render
    [empty-fragment] "◊(when false)"
    [(fragment "b")] "◊(if false)«a»«b»"))
