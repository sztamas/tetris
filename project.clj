(defproject tetris "0.1.0-SNAPSHOT"
  :description "FIXME: write this!"
  :url "http://example.com/FIXME"
  :license {:name "Eclipse Public License"
            :url "http://www.eclipse.org/legal/epl-v10.html"}
  :dependencies [[org.clojure/clojure "1.12.8"]
                 [org.clojure/clojurescript "1.12.145"]
                 [org.clojure/core.async "1.9.865"]]

  :plugins [[lein-cljsbuild "1.1.8"]]

  :cljsbuild {
    :builds [{:source-paths ["src"]
              :compiler {
                :output-to "resources/public/js/compiled/tetris.js"
                :output-dir "resources/public/js/compiled/out"
                :optimizations :none}}
             {:id "release"
              :source-paths ["src"]
              :compiler {
                :output-to "resources/public/js/tetris_prod.js"
                :output-dir "resources/public/js/compiled/prod-out"
                :optimizations :advanced
                :pretty-print false}}
             ]})
