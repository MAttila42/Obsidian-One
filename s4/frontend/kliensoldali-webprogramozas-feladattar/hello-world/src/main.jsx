import React from "react";
import { createRoot } from "react-dom/client";
import "./index.css";
import Hello from './Hello';
import {
  Card,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card"

const container = document.getElementById("root");
const root = createRoot(container);
root.render(
  <React.StrictMode>
    <Hello name='Asd' age='123'>
      <p>Message!</p>
      <p>More message!</p>
      <Card>
        <CardHeader>
          <CardTitle>Card Title</CardTitle>
          <CardDescription>Card Description</CardDescription>
        </CardHeader>
        <CardContent>
          <p>Card Content</p>
        </CardContent>
        <CardFooter>
          <p>Card Footer</p>
        </CardFooter>
      </Card>
    </Hello>
  </React.StrictMode>
);
